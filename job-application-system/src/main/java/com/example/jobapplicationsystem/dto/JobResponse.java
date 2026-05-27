package com.example.jobapplicationsystem.dto;

import com.example.jobapplicationsystem.entity.Job;

public record JobResponse(Long id, String companyName, String role, Double packageAmount) {

    public static JobResponse from(Job job) {
        return new JobResponse(job.getId(), job.getCompanyName(), job.getRole(), job.getPackageAmount());
    }
}
