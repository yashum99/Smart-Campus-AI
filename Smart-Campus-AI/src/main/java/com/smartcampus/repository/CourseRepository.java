package com.smartcampus.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartcampus.entiy.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {

	boolean existsByCourseCode(String courseCode);
}
