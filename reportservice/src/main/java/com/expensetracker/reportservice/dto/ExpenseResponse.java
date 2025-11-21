package com.expensetracker.reportservice.dto;

import java.time.LocalDate;

public class ExpenseResponse {

    private Long id;
    private String title;
    private Double amount;
    private String category;
    private LocalDate date;

    public ExpenseResponse() {}

    public ExpenseResponse(Long id, String title, Double amount, String category, LocalDate date) {
        this.id = id;
        this.title = title;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    // getters and setters
}

