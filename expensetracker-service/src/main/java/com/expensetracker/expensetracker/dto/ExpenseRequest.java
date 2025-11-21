package com.expensetracker.expensetracker.dto;

import com.expensetracker.expensetracker.enums.PaymentMethod;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ExpenseRequest {
    private String title;
    private String description;
    private double amount;
    private LocalDate date;
    private PaymentMethod paymentMethod;
    private Long categoryId; // category reference
}
