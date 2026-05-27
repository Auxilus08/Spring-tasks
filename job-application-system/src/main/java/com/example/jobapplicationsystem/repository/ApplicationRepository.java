package com.example.jobapplicationsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.jobapplicationsystem.entity.Application;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

    // Derived query used to reject a second application from the same student
    // to the same job "Job_Id" navigates the relationship to Job.id.
    boolean existsByStudentIdAndJob_Id(Long studentId, Long jobId);
}
