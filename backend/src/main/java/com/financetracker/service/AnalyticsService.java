package com.financetracker.service;

import com.financetracker.dto.AnalyticsDTO;
import com.financetracker.dto.CategoryBudgetDTO;
import com.financetracker.dto.CategoryExpenseDTO;
import com.financetracker.model.Expense;
import com.financetracker.repository.BudgetRepository;
import com.financetracker.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;

@Service
@Transactional
public class AnalyticsService {
    
    @Autowired
    private ExpenseRepository expenseRepository;
    
    @Autowired
    private BudgetRepository budgetRepository;

    public AnalyticsDTO getAnalytics(LocalDate startDate, LocalDate endDate) {
        AnalyticsDTO analytics = new AnalyticsDTO();
        
        // Total expenses
        BigDecimal totalExpenses = expenseRepository.sumByDateRange(startDate, endDate);
        if (totalExpenses == null) {
            totalExpenses = BigDecimal.ZERO;
        }
        analytics.setTotalExpenses(totalExpenses);
        
        // Expenses by category
        List<Expense> expenses = expenseRepository.findByDateBetween(startDate, endDate);
        Map<String, CategoryExpenseDTO> categoryMap = new HashMap<>();
        
        for (Expense expense : expenses) {
            String categoryName = expense.getCategory().getName();
            CategoryExpenseDTO dto = categoryMap.getOrDefault(categoryName, 
                    new CategoryExpenseDTO(categoryName, BigDecimal.ZERO, 0L));
            dto.setTotalAmount(dto.getTotalAmount().add(expense.getAmount()));
            dto.setExpenseCount(dto.getExpenseCount() + 1);
            categoryMap.put(categoryName, dto);
        }
        
        analytics.setExpensesByCategory(new ArrayList<>(categoryMap.values()));
        
        // Monthly expenses
        Map<String, BigDecimal> monthlyExpenses = new TreeMap<>();
        for (Expense expense : expenses) {
            YearMonth yearMonth = YearMonth.from(expense.getDate());
            String monthKey = yearMonth.toString();
            monthlyExpenses.put(monthKey, 
                    monthlyExpenses.getOrDefault(monthKey, BigDecimal.ZERO)
                            .add(expense.getAmount()));
        }
        analytics.setMonthlyExpenses(monthlyExpenses);
        
        // Total budget and remaining budget
        // Find budgets that overlap with the requested date range
        List<com.financetracker.model.Budget> overlappingBudgets = 
                budgetRepository.findBudgetsOverlappingDateRange(startDate, endDate);
        
        // Calculate total budget from overlapping budgets
        BigDecimal totalBudget = overlappingBudgets.stream()
                .map(b -> b.getAmount())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        analytics.setTotalBudget(totalBudget);
        
        // Calculate remaining budget per category, then sum
        // This ensures budgets are matched correctly with their category expenses
        Map<Long, BigDecimal> budgetByCategory = new HashMap<>();
        for (com.financetracker.model.Budget budget : overlappingBudgets) {
            Long categoryId = budget.getCategory().getId();
            // If multiple budgets exist for same category in date range, sum them
            budgetByCategory.put(categoryId, 
                    budgetByCategory.getOrDefault(categoryId, BigDecimal.ZERO)
                            .add(budget.getAmount()));
        }
        
        // Calculate expenses per category
        Map<Long, BigDecimal> expensesByCategory = new HashMap<>();
        for (Expense expense : expenses) {
            Long categoryId = expense.getCategory().getId();
            expensesByCategory.put(categoryId,
                    expensesByCategory.getOrDefault(categoryId, BigDecimal.ZERO)
                            .add(expense.getAmount()));
        }
        
        // Calculate remaining budget: sum of (budget - expenses) for each category
        BigDecimal remainingBudget = BigDecimal.ZERO;
        for (Map.Entry<Long, BigDecimal> budgetEntry : budgetByCategory.entrySet()) {
            Long categoryId = budgetEntry.getKey();
            BigDecimal categoryBudget = budgetEntry.getValue();
            BigDecimal categoryExpenses = expensesByCategory.getOrDefault(categoryId, BigDecimal.ZERO);
            remainingBudget = remainingBudget.add(categoryBudget.subtract(categoryExpenses));
        }
        
        // If there are expenses without budgets, subtract them from remaining
        for (Map.Entry<Long, BigDecimal> expenseEntry : expensesByCategory.entrySet()) {
            Long categoryId = expenseEntry.getKey();
            if (!budgetByCategory.containsKey(categoryId)) {
                // Category has expenses but no budget - subtract from remaining
                remainingBudget = remainingBudget.subtract(expenseEntry.getValue());
            }
        }
        
        analytics.setRemainingBudget(remainingBudget);
        
        // Build budgets by category list for detailed view
        List<CategoryBudgetDTO> budgetsByCategoryList = new ArrayList<>();
        Set<Long> allCategoryIds = new HashSet<>();
        allCategoryIds.addAll(budgetByCategory.keySet());
        allCategoryIds.addAll(expensesByCategory.keySet());
        
        for (Long categoryId : allCategoryIds) {
            BigDecimal budget = budgetByCategory.getOrDefault(categoryId, BigDecimal.ZERO);
            BigDecimal expense = expensesByCategory.getOrDefault(categoryId, BigDecimal.ZERO);
            BigDecimal remaining = budget.subtract(expense);
            
            // Get category name from expenses or budgets
            String categoryName = "Unknown";
            for (Expense exp : expenses) {
                if (exp.getCategory().getId().equals(categoryId)) {
                    categoryName = exp.getCategory().getName();
                    break;
                }
            }
            if (categoryName.equals("Unknown")) {
                for (com.financetracker.model.Budget bud : overlappingBudgets) {
                    if (bud.getCategory().getId().equals(categoryId)) {
                        categoryName = bud.getCategory().getName();
                        break;
                    }
                }
            }
            
            budgetsByCategoryList.add(new CategoryBudgetDTO(
                    categoryName,
                    categoryId,
                    budget,
                    expense,
                    remaining
            ));
        }
        
        analytics.setBudgetsByCategory(budgetsByCategoryList);
        
        return analytics;
    }
}

