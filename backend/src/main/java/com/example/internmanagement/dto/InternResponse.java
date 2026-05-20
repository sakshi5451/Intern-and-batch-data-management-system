package com.example.internmanagement.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class InternResponse {
    private Long id;
    private String internId;
    private String name;
    private String email;
    private String mobile;
    private String idCardType;
    private LocalDate joiningDate;
    private Long batchId;
}
