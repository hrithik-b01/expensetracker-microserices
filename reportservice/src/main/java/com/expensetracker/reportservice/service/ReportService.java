package com.expensetracker.reportservice.service;

import com.expensetracker.reportservice.client.ExpenseClient;
import com.expensetracker.reportservice.dto.ExpenseDto;
import com.expensetracker.reportservice.dto.MonthlyReportResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
//
//@Service
//@RequiredArgsConstructor
//public class ReportService {
//
//    private final ExpenseClient expenseClient;
//
//    public MonthlyReportResponse generateMonthlyReport(String token, int year, int month) {
//
//        List<ExpenseDto> expenses = expenseClient.getUserExpenses(token);
//
//        List<ExpenseDto> filtered = expenses.stream()
//                .filter(e -> e.getDate().getYear() == year &&
//                        e.getDate().getMonthValue() == month)
//                .toList();
//
//        double totalSpent = filtered.stream()
//                .mapToDouble(ExpenseDto::getAmount)
//                .sum();
//
//        Map<String, Double> categoryTotals = filtered.stream()
//                .collect(Collectors.groupingBy(
//                        ExpenseDto::getCategoryName,
//                        Collectors.summingDouble(ExpenseDto::getAmount)
//                ));
//
//        Map<String, Double> paymentTotals = filtered.stream()
//                .collect(Collectors.groupingBy(
//                        ExpenseDto::getPaymentMethod,
//                        Collectors.summingDouble(ExpenseDto::getAmount)
//                ));
//
//        Map<String, Double> dailyTrend = filtered.stream()
//                .collect(Collectors.groupingBy(
//                        e -> e.getDate().toString(),
//                        Collectors.summingDouble(ExpenseDto::getAmount)
//                ));
//
//        return new MonthlyReportResponse(
//                year,
//                month,
//                totalSpent,
//                categoryTotals,
//                paymentTotals,
//                dailyTrend
//        );
//    }
//}


@Service
@RequiredArgsConstructor
public class ReportService {

    private final ExpenseClient expenseClient;

    public MonthlyReportResponse generateMonthlyReport(String token, int year, int month) {

        // 🔹 Get all expenses from Expense Service
        List<ExpenseDto> expenses = expenseClient.getUserExpenses(token);

        // 🔹 Filter by year/month
        List<ExpenseDto> filtered = expenses.stream()
                .filter(e -> e.getDate().getYear() == year &&
                        e.getDate().getMonthValue() == month)
                .toList();

        // No expenses? Return empty report
        if (filtered.isEmpty()) {
            return new MonthlyReportResponse(
                    year,
                    month,
                    0,
                    Map.of(),
                    Map.of(),
                    Map.of(),
                    0,
                    null,
                    null,
                    0,
                    null,
                    Map.of(),
                    Map.of()
            );
        }

        double totalSpent = filtered.stream()
                .mapToDouble(ExpenseDto::getAmount)
                .sum();

        // Category totals
        Map<String, Double> categoryTotals = filtered.stream()
                .collect(Collectors.groupingBy(
                        ExpenseDto::getCategoryName,
                        Collectors.summingDouble(ExpenseDto::getAmount)
                ));

        // Payment method totals
        Map<String, Double> paymentTotals = filtered.stream()
                .collect(Collectors.groupingBy(
                        ExpenseDto::getPaymentMethod,
                        Collectors.summingDouble(ExpenseDto::getAmount)
                ));

        // Daily spending trend
        Map<String, Double> dailyTrend = filtered.stream()
                .collect(Collectors.groupingBy(
                        e -> e.getDate().toString(),
                        Collectors.summingDouble(ExpenseDto::getAmount)
                ));

        // 🔥 New analytics

        int transactionCount = filtered.size();

        // Highest spending category
        String topCategory = categoryTotals.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);

        // Highest spending day
        String highestSpendingDay = dailyTrend.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);

        // Average daily spending
        double averageDailySpend = dailyTrend.values().stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0.0);

        // Largest single expense
        ExpenseDto largestExpense = filtered.stream()
                .max(Comparator.comparingDouble(ExpenseDto::getAmount))
                .orElse(null);

        // Category percentage split
        Map<String, Double> categoryPercentage = categoryTotals.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        e -> (e.getValue() / totalSpent) * 100.0
                ));

        // Payment method percentage
        Map<String, Double> paymentPercentage = paymentTotals.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        e -> (e.getValue() / totalSpent) * 100.0
                ));

        return new MonthlyReportResponse(
                year,
                month,
                totalSpent,
                categoryTotals,
                paymentTotals,
                dailyTrend,
                transactionCount,
                topCategory,
                highestSpendingDay,
                averageDailySpend,
                largestExpense,
                categoryPercentage,
                paymentPercentage
        );
    }
}


