package com.expensetracker.reportservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Map;

@Data
@AllArgsConstructor
public class MonthlyReportResponse {
    private int year;
    private int month;
    private double totalSpent;
    private Map<String, Double> categoryTotals;
    private Map<String, Double> paymentMethodTotals;
    private Map<String, Double> dailyTrend;
    private int transactionCount;
    private String topCategory;
    private String highestSpendingDay;
    private double averageDailySpend;
    private ExpenseDto largestExpense;
    private Map<String, Double> categoryPercentage;
    private Map<String, Double> paymentPercentage;
}

