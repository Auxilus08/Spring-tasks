package com.example.jobapplicationsystem.dto;

import java.time.LocalDateTime;

import com.example.jobapplicationsystem.entity.Application;
import com.example.jobapplicationsystem.entity.ApplicationStatus;

public record ApplicationResponse(
        Long id,
        Long studentId,
        Long jobId,
        String companyName,
        String role,
        ApplicationStatus status,
        LocalDateTime applicationDate) {

    public static ApplicationResponse from(Application application) {
        return new ApplicationResponse(
                application.getId(),
                application.getStudentId(),
                application.getJob().getId(),
                application.getJob().getCompanyName(),
                application.getJob().getRole(),
                application.getStatus(),
                application.getApplicationDate());
    }
}
