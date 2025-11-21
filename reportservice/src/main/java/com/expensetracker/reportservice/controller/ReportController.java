package com.expensetracker.reportservice.controller;

import com.expensetracker.reportservice.dto.MonthlyReportResponse;
import com.expensetracker.reportservice.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/monthly")
    public ResponseEntity<MonthlyReportResponse> monthlyReport(
            @RequestHeader("Authorization") String token,
            @RequestParam int year,
            @RequestParam int month
    ) {
        MonthlyReportResponse response = reportService.generateMonthlyReport(token, year, month);
        return ResponseEntity.ok(response);
    }
}

