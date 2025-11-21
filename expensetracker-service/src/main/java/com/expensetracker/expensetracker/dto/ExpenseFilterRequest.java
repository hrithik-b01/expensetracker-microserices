package com.expensetracker.expensetracker.dto;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
public class ExpenseFilterRequest {
    private String title;
    private Long categoryId;

    private LocalDate startDate;
    private LocalDate endDate;

    private int page = 0;
    private int size;
    private String sort = "date,desc";
}

