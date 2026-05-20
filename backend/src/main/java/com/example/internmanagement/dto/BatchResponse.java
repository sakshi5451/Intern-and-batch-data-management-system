package com.example.internmanagement.dto;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class BatchResponse {
    private Long id;
    private LocalDate startDate;
    private LocalDate endDate;
    private int totalInternCount;
    private List<InternResponse> interns;
}
