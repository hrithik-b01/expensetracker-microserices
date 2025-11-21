package com.expensetracker.expensetracker.service;

import com.expensetracker.expensetracker.dto.*;
import com.expensetracker.expensetracker.model.Category;
import com.expensetracker.expensetracker.model.Expense;
import com.expensetracker.expensetracker.model.User;
import com.expensetracker.expensetracker.repository.CategoryRepository;
import com.expensetracker.expensetracker.repository.ExpenseRepository;
import com.expensetracker.expensetracker.repository.UserRepository;
import com.expensetracker.expensetracker.utils.ExpenseSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public ExpenseResponse createExpense(String userEmail, ExpenseRequest creExpenseRequest) {

        User user = userRepository.findByEmail(userEmail).orElseThrow();
        Category category = categoryRepository.findById(creExpenseRequest.getCategoryId()).orElseThrow();

        Expense expense = new Expense();
        expense.setTitle(creExpenseRequest.getTitle());
        expense.setDescription(creExpenseRequest.getDescription());
        expense.setAmount(creExpenseRequest.getAmount());
        expense.setDate(creExpenseRequest.getDate());
        expense.setPaymentMethod(creExpenseRequest.getPaymentMethod());
        expense.setUser(user);
        expense.setCategory(category);

        expenseRepository.save(expense);
        return mapToResponse(expense);
    }

    public PaginatedResponse<ExpenseResponse> getExpenses(String userEmail, ExpenseFilterRequest filter) {
        User user = userRepository.findByEmail(userEmail).orElseThrow();

        var spec = ExpenseSpecification.withFilters(filter)
                .and((root, query, cb) -> cb.equal(root.get("user"), user));
        var pageable = PageRequest.of(filter.getPage(), filter.getSize());
        Page<Expense> expensePage = expenseRepository.findAll(spec, pageable);

        // Map to response DTOs
        List<ExpenseResponse> data = expensePage.getContent()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        // Build paginated response
        return PaginatedResponse.<ExpenseResponse>builder()
                .data(data)
                .totalElements(expensePage.getTotalElements())
                .totalPages(expensePage.getTotalPages())
                .number(expensePage.getNumber())
                .size(expensePage.getSize())
                .numberOfElements(expensePage.getNumberOfElements())
                .build();
    }


//    public List<ExpenseResponse> getExpenses(String userEmail) {
//        User user = userRepository.findByEmail(userEmail).orElseThrow();
//        List<Expense> expensePage = expenseRepository.findByUser(user);
//
//        // Map to response DTOs
//
//        return expensePage
//                .stream()
//                .map(this::mapToResponse)
//                .collect(Collectors.toList());
//    }

    public ExpenseListResponse getExpenses(String userEmail) {
        User user = userRepository.findByEmail(userEmail).orElseThrow();
        List<Expense> expenses = expenseRepository.findByUser(user);

        List<ExpenseResponse> mapped = expenses.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        return new ExpenseListResponse(mapped);
    }

    public ExpenseResponse updateExpense(String userEmail, Long id, ExpenseRequest request) {
        User user = userRepository.findByEmail(userEmail).orElseThrow();

        Expense expense = expenseRepository.findById(id).orElseThrow();
        if (!expense.getUser().equals(user)) {
            throw new RuntimeException("Unauthorized to update this expense");
        }


        Category category = categoryRepository.findById(request.getCategoryId()).orElseThrow();

        expense.setTitle(request.getTitle());
        expense.setDescription(request.getDescription());
        expense.setAmount(request.getAmount());
        expense.setDate(request.getDate());
        expense.setPaymentMethod(request.getPaymentMethod());
        expense.setCategory(category);

        expenseRepository.save(expense);
        return mapToResponse(expense);
    }

    public void deleteExpense(String userEmail, Long id) {
        User user = userRepository.findByEmail(userEmail).orElseThrow();

        Expense expense = expenseRepository.findById(id).orElseThrow();
        if (!expense.getUser().equals(user)) {
            throw new RuntimeException("Unauthorized to delete this expense");
        }

        expenseRepository.delete(expense);
    }

    public List<ExpenseResponse> getExpensesByCategory(String userEmail, Long categoryId) {
        User user = userRepository.findByEmail(userEmail).orElseThrow();
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        return expenseRepository.findByUserAndCategory(user, category)
                .stream().
                map(this::mapToResponse).
                collect(Collectors.toList());

    }

    private ExpenseResponse mapToResponse(Expense expense) {
        return new ExpenseResponse(
                expense.getId(),
                expense.getTitle(),
                expense.getDescription(),
                expense.getAmount(),
                expense.getDate(),
                expense.getPaymentMethod(),
                expense.getCategory().getName()
        );
    }
}

