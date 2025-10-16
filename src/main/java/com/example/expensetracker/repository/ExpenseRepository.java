package com.example.expensetracker.repository;

import com.example.expensetracker.domain.Expense;
import java.time.LocalDate;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    Page<Expense> findByUserIdAndSpentAtBetween(Long userId, LocalDate start, LocalDate end, Pageable pageable);
}
