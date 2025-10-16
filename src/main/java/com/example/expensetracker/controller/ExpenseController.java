package com.example.expensetracker.controller;

import com.example.expensetracker.domain.Expense;
import com.example.expensetracker.service.ExpenseService;
import java.time.LocalDate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/expenses")
public class ExpenseController {
    private final ExpenseService service;
    public ExpenseController(ExpenseService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<Expense> create(@RequestBody Expense e) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createExpense(e));
    }

    @GetMapping
    public Page<Expense> list(@RequestParam Long userId,
                              @RequestParam LocalDate start,
                              @RequestParam LocalDate end,
                              Pageable pageable) {
        return service.listExpenses(userId, start, end, pageable);
    }
}
