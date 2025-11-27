package com.example.StudentForm.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.StudentForm.entity.Student;

public interface StudentRepo extends JpaRepository<Student, Long> {
}
