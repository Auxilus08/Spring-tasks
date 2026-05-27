package com.example.jobapplicationsystem.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.jobapplicationsystem.dto.ApplicationResponse;
import com.example.jobapplicationsystem.dto.ApplyRequest;
import com.example.jobapplicationsystem.entity.Application;
import com.example.jobapplicationsystem.entity.ApplicationStatus;
import com.example.jobapplicationsystem.entity.Job;
import com.example.jobapplicationsystem.exception.DuplicateApplicationException;
import com.example.jobapplicationsystem.exception.ResourceNotFoundException;
import com.example.jobapplicationsystem.repository.ApplicationRepository;
import com.example.jobapplicationsystem.repository.JobRepository;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final JobRepository jobRepository;

    public ApplicationService(ApplicationRepository applicationRepository, JobRepository jobRepository) {
        this.applicationRepository = applicationRepository;
        this.jobRepository = jobRepository;
    }

    @Transactional
    public ApplicationResponse apply(ApplyRequest request) {
        Job job = jobRepository.findById(request.jobId())
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + request.jobId()));

        if (applicationRepository.existsByStudentIdAndJob_Id(request.studentId(), request.jobId())) {
            throw new DuplicateApplicationException(request.studentId(), request.jobId());
        }

        Application application = new Application();
        application.setStudentId(request.studentId());
        application.setJob(job);
        application.setStatus(ApplicationStatus.APPLIED);
        application.setApplicationDate(LocalDateTime.now());

        return ApplicationResponse.from(applicationRepository.save(application));
    }

    public List<ApplicationResponse> findAll() {
        return applicationRepository.findAll().stream().map(ApplicationResponse::from).toList();
    }
}
