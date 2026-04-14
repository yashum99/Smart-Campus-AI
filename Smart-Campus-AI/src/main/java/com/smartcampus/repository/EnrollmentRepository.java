package com.smartcampus.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartcampus.entiy.Enrollment;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {


	    boolean existsByStudent_IdAndCourse_Id(Long studentId, Long courseId);

	    List<Enrollment> findByStudent_Id(Long studentId);

	    List<Enrollment> findByCourse_Id(Long courseId);
	    
	    Optional<Enrollment> findByStudent_IdAndCourse_Id(Long studentId, Long courseId);

	}

