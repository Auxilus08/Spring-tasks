package com.example.jobapplicationsystem.dto;

import jakarta.validation.constraints.NotNull;

public record ApplyRequest(
        @NotNull(message = "studentId is required") Long studentId,
        @NotNull(message = "jobId is required") Long jobId) {
}
