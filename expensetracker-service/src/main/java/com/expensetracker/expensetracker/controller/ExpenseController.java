package com.expensetracker.expensetracker.controller;

import com.expensetracker.expensetracker.dto.*;
import com.expensetracker.expensetracker.service.ExpenseService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;

    @PostMapping
    public ResponseEntity<ExpenseResponse> createExpense(
            HttpServletRequest request,
            @RequestBody ExpenseRequest createExpenseRequest) {
        String email = (String) request.getAttribute("userEmail");
        return ResponseEntity.ok(expenseService.createExpense(email, createExpenseRequest));
    }

    @GetMapping
    public ResponseEntity<PaginatedResponse<ExpenseResponse>> getExpenses(
            HttpServletRequest request,
            @RequestBody ExpenseFilterRequest filter) {
        String email = (String) request.getAttribute("userEmail");
        PaginatedResponse<ExpenseResponse> response = expenseService.getExpenses(email, filter);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/allExpenses")
    public ResponseEntity<ExpenseListResponse> getExpenses(
            HttpServletRequest request) {
        String email = (String) request.getAttribute("userEmail");
        return ResponseEntity.ok(expenseService.getExpenses(email));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExpenseResponse> updateExpense(
            HttpServletRequest request,
            @PathVariable Long id,
            @RequestBody ExpenseRequest updateExpenseRequest) {
        String email = (String) request.getAttribute("userEmail");
        return ResponseEntity.ok(expenseService.updateExpense(email, id, updateExpenseRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpense(
            HttpServletRequest request,
            @PathVariable Long id) {
        String email = (String) request.getAttribute("userEmail");
        expenseService.deleteExpense(email, id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<ExpenseResponse>> getExpensesByCategory(
            HttpServletRequest request,
            @PathVariable Long categoryId) {
        String email = (String) request.getAttribute("userEmail");
        List<ExpenseResponse> expenses = expenseService.getExpensesByCategory(email, categoryId);
        return ResponseEntity.ok(expenses);
    }
}
