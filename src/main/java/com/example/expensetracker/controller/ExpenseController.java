package com.example.expensetracker.controller;

import com.example.expensetracker.model.Expense;
import com.example.expensetracker.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    // Add Expense
    @PostMapping
    public Expense addExpense(@Valid @RequestBody Expense expense) {
        return expenseService.saveExpense(expense);
    }

    // View All Expenses
    @GetMapping
    public List<Expense> getAllExpenses() {
        return expenseService.getAllExpenses();
    }

    // Filter Expenses by Category
    @GetMapping("/category/{category}")
    public List<Expense> getExpensesByCategory(@PathVariable String category) {
        return expenseService.getExpensesByCategory(category);
    }

    // Calculate Total Expenses
    @GetMapping("/total")
    public Map<String, BigDecimal> getTotalExpenses() {
        Map<String, BigDecimal> response = new HashMap<>();
        response.put("total", expenseService.getTotalExpenses());
        return response;
    }

    // Calculate Total Expenses by Category
    @GetMapping("/total/{category}")
    public Map<String, Object> getTotalByCategory(@PathVariable String category) {
        Map<String, Object> response = new HashMap<>();
        response.put("category", category);
        response.put("total", expenseService.getTotalByCategory(category));
        return response;
    }

    // Delete Expense
    @DeleteMapping("/{id}")
    public void deleteExpense(@PathVariable Long id) {
        expenseService.deleteExpenseById(id);
    }
}