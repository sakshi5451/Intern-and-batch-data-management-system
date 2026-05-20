package com.example.internmanagement.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class BatchRequest {

    @NotNull(message = "Start date is mandatory")
    private LocalDate startDate;
}
