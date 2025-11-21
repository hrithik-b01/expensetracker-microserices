package com.expensetracker.reportservice.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ExpenseDto {
    private Long id;
    private String title;
    private String description;
    private double amount;
    private String categoryName;
    private LocalDate date;
    private String paymentMethod;
}

