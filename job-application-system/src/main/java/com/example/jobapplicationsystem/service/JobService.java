package com.example.jobapplicationsystem.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.jobapplicationsystem.dto.JobRequest;
import com.example.jobapplicationsystem.dto.JobResponse;
import com.example.jobapplicationsystem.entity.Job;
import com.example.jobapplicationsystem.repository.JobRepository;

@Service
public class JobService {

    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public JobResponse create(JobRequest request) {
        Job job = new Job();
        job.setCompanyName(request.companyName());
        job.setRole(request.role());
        job.setPackageAmount(request.packageAmount());
        return JobResponse.from(jobRepository.save(job));
    }

    public List<JobResponse> findAll() {
        return jobRepository.findAll().stream().map(JobResponse::from).toList();
    }
}
