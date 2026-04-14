package com.smartcampus.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartcampus.entiy.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

	boolean existsByEmail(String email);
}
