package com.expensetracker.expensetracker.dto;

import com.expensetracker.expensetracker.enums.PaymentMethod;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExpenseResponse {
    private Long id;
    private String title;
    private String description;
    private double amount;
    private LocalDate date;
    private PaymentMethod paymentMethod;
    private String categoryName;
}

