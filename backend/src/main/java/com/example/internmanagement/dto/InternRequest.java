package com.example.internmanagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.time.LocalDate;

@Data
public class InternRequest {

    @NotBlank(message = "Name is mandatory")
    private String name;

    @NotBlank(message = "Email is mandatory")
    @Email(message = "Email should be valid")
    private String email;

    @NotBlank(message = "Mobile number is mandatory")
    @Pattern(regexp = "^\\d{10}$", message = "Mobile number should be exactly 10 digits")
    private String mobile;

    @NotBlank(message = "ID Card Type is mandatory (PREMIUM or FREE)")
    @Pattern(regexp = "^(PREMIUM|FREE)$", message = "ID Card Type must be PREMIUM or FREE")
    private String idCardType;

    @NotNull(message = "Joining date is mandatory")
    private LocalDate joiningDate;

    @NotNull(message = "Batch ID is mandatory")
    private Long batchId;
}
