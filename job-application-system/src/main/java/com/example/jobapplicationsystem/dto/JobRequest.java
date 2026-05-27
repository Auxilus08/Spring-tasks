package com.example.jobapplicationsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record JobRequest(
        @NotBlank(message = "companyName is required") String companyName,
        @NotBlank(message = "role is required") String role,
        @NotNull(message = "packageAmount is required")
        @Positive(message = "packageAmount must be greater than 0") Double packageAmount) {
}
