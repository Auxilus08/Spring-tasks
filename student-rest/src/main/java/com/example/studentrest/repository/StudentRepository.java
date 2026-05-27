package com.example.studentrest.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.studentrest.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByBranchIgnoreCase(String branch);
}
