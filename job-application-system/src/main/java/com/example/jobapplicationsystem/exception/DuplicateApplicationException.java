package com.example.jobapplicationsystem.exception;

public class DuplicateApplicationException extends RuntimeException {

    public DuplicateApplicationException(Long studentId, Long jobId) {
        super("Student " + studentId + " has already applied to job " + jobId);
    }
}
