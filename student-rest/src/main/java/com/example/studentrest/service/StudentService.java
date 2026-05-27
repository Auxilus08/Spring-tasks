package com.example.studentrest.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.studentrest.entity.Student;
import com.example.studentrest.exception.StudentNotFoundException;
import com.example.studentrest.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Student create(Student student) {
        return repository.save(student);
    }

    public List<Student> findAll() {
        return repository.findAll();
    }

    public Student findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new StudentNotFoundException(id));
    }

    public List<Student> findByBranch(String branch) {
        return repository.findByBranchIgnoreCase(branch);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new StudentNotFoundException(id);
        }
        repository.deleteById(id);
    }
}
