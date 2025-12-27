package com.financetracker.repository;

import com.financetracker.model.Budget;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface BudgetRepository extends JpaRepository<Budget, Long> {
    List<Budget> findByCategoryId(Long categoryId);
    
    @Query("SELECT b FROM Budget b WHERE b.category.id = :categoryId AND " +
           "(:date BETWEEN b.startDate AND b.endDate)")
    Optional<Budget> findActiveBudgetByCategoryAndDate(@Param("categoryId") Long categoryId, 
                                                        @Param("date") LocalDate date);
    
    @Query("SELECT b FROM Budget b WHERE :date BETWEEN b.startDate AND b.endDate")
    List<Budget> findActiveBudgetsByDate(@Param("date") LocalDate date);
    
    @Query("SELECT b FROM Budget b WHERE " +
           "(b.startDate <= :endDate AND b.endDate >= :startDate)")
    List<Budget> findBudgetsOverlappingDateRange(@Param("startDate") LocalDate startDate, 
                                                  @Param("endDate") LocalDate endDate);
}

