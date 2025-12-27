package com.financetracker.service;

import com.financetracker.dto.BudgetDTO;
import com.financetracker.model.Budget;
import com.financetracker.model.Category;
import com.financetracker.repository.BudgetRepository;
import com.financetracker.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class BudgetService {
    
    @Autowired
    private BudgetRepository budgetRepository;
    
    @Autowired
    private CategoryRepository categoryRepository;

    public List<BudgetDTO> getAllBudgets() {
        return budgetRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public BudgetDTO getBudgetById(Long id) {
        Budget budget = budgetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Budget not found with id: " + id));
        return convertToDTO(budget);
    }

    public List<BudgetDTO> getBudgetsByCategory(Long categoryId) {
        return budgetRepository.findByCategoryId(categoryId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public BudgetDTO createBudget(BudgetDTO budgetDTO) {
        if (budgetDTO.getStartDate().isAfter(budgetDTO.getEndDate())) {
            throw new RuntimeException("Start date must be before end date");
        }
        
        Category category = categoryRepository.findById(budgetDTO.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + budgetDTO.getCategoryId()));
        
        Budget budget = convertToEntity(budgetDTO);
        budget.setCategory(category);
        Budget saved = budgetRepository.save(budget);
        return convertToDTO(saved);
    }

    public BudgetDTO updateBudget(Long id, BudgetDTO budgetDTO) {
        Budget budget = budgetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Budget not found with id: " + id));
        
        if (budgetDTO.getStartDate().isAfter(budgetDTO.getEndDate())) {
            throw new RuntimeException("Start date must be before end date");
        }
        
        Category category = categoryRepository.findById(budgetDTO.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + budgetDTO.getCategoryId()));
        
        budget.setAmount(budgetDTO.getAmount());
        budget.setStartDate(budgetDTO.getStartDate());
        budget.setEndDate(budgetDTO.getEndDate());
        budget.setCategory(category);
        
        Budget updated = budgetRepository.save(budget);
        return convertToDTO(updated);
    }

    public void deleteBudget(Long id) {
        if (!budgetRepository.existsById(id)) {
            throw new RuntimeException("Budget not found with id: " + id);
        }
        budgetRepository.deleteById(id);
    }

    private BudgetDTO convertToDTO(Budget budget) {
        BudgetDTO dto = new BudgetDTO();
        dto.setId(budget.getId());
        dto.setAmount(budget.getAmount());
        dto.setStartDate(budget.getStartDate());
        dto.setEndDate(budget.getEndDate());
        dto.setCategoryId(budget.getCategory().getId());
        dto.setCategoryName(budget.getCategory().getName());
        dto.setCreatedAt(budget.getCreatedAt());
        dto.setUpdatedAt(budget.getUpdatedAt());
        return dto;
    }

    private Budget convertToEntity(BudgetDTO budgetDTO) {
        Budget budget = new Budget();
        budget.setAmount(budgetDTO.getAmount());
        budget.setStartDate(budgetDTO.getStartDate());
        budget.setEndDate(budgetDTO.getEndDate());
        return budget;
    }
}

