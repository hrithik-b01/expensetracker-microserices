package com.expensetracker.reportservice.dto;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@RequiredArgsConstructor
public class ExpenseListResponse {

    private List<ExpenseDto> expenses;

    public ExpenseListResponse(List<ExpenseDto> expenses) {
        this.expenses = expenses;
    }
}

