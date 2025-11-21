package com.expensetracker.expensetracker.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaginatedResponse<T> {
    private List<T> data;
    private long totalElements;
    private int totalPages;
    private int number;
    private int size;
    private int numberOfElements;
}
