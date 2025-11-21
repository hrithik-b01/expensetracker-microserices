package com.expensetracker.expensetracker.controller;

import com.expensetracker.expensetracker.dto.CategoryRequest;
import com.expensetracker.expensetracker.model.Category;
import com.expensetracker.expensetracker.service.CategoryService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;


    // Add new category
    @PostMapping
    public ResponseEntity<Category> addCategory(HttpServletRequest request,
                                                @RequestBody CategoryRequest categoryRequest) {
        String email = (String) request.getAttribute("userEmail");
        Category category = categoryService.addCategory(categoryRequest, email);
        return ResponseEntity.ok(category);
    }

    // Get all categories for user
    @GetMapping
    public ResponseEntity<List<Category>> getUserCategories(HttpServletRequest request) {
        String email = (String) request.getAttribute("userEmail");
        List<Category> categories = categoryService.getUserCategories(email);
        return ResponseEntity.ok(categories);
    }
}

