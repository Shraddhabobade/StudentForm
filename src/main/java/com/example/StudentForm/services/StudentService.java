package com.example.StudentForm.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.StudentForm.entity.Student;
import com.example.StudentForm.repo.StudentRepo;

@Service
public class StudentService {

    private final StudentRepo repo;

    public StudentService(StudentRepo repo) {
        this.repo = repo;
    }

    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    public void saveStudent(Student s) {
        repo.save(s);
    }

    public Student getStudentById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void deleteStudent(Long id) {
        repo.deleteById(id);
    }
}
