package com.expensetracker.expensetracker.dto;

import lombok.*;

@Data
@Getter
@Setter
public class AuthResponse {
    private String token;

    public AuthResponse() {}

    public AuthResponse(String token) {
        this.token = token;
    }
}
