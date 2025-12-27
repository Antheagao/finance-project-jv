package com.financetracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryBudgetDTO {
    private String categoryName;
    private Long categoryId;
    private BigDecimal budgetAmount;
    private BigDecimal expenseAmount;
    private BigDecimal remainingBudget;
}

