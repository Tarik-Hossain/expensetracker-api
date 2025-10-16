package com.example.expensetracker.service;

import com.example.expensetracker.domain.Expense;
import com.example.expensetracker.repository.ExpenseRepository;
import java.time.LocalDate;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
public class ExpenseService {
    private final ExpenseRepository repo;
    public ExpenseService(ExpenseRepository repo) { this.repo = repo; }

    public Expense createExpense(Expense e) { return repo.save(e); }

    public Page<Expense> listExpenses(Long userId, LocalDate start, LocalDate end, Pageable pageable) {
        return repo.findByUserIdAndSpentAtBetween(userId, start, end, pageable);
    }
}
