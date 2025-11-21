package com.expensetracker.reportservice.client;

import com.expensetracker.reportservice.dto.ExpenseDto;
import com.expensetracker.reportservice.dto.ExpenseListResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ExpenseClient {

    private final RestTemplate restTemplate;
    private final String EXPENSE_SERVICE_URL = "http://localhost:8085/api/expenses/allExpenses";

    public List<ExpenseDto> getUserExpenses(String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", token);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<ExpenseListResponse> response = restTemplate.exchange(
                EXPENSE_SERVICE_URL,
                HttpMethod.GET,
                entity,
                ExpenseListResponse.class
        );

        return response.getBody().getExpenses();
    }
}

