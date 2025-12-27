package com.financetracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnalyticsDTO {
    private BigDecimal totalExpenses;
    private BigDecimal totalBudget;
    private BigDecimal remainingBudget;
    private List<CategoryExpenseDTO> expensesByCategory;
    private List<CategoryBudgetDTO> budgetsByCategory;
    private Map<String, BigDecimal> monthlyExpenses;
}

