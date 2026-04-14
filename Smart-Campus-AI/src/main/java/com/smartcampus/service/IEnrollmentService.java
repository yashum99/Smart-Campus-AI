package com.smartcampus.service;

import java.util.List;

import com.smartcampus.dto.AttendanceUpdateRequestDto;
import com.smartcampus.dto.EnrollmentRequestDto;
import com.smartcampus.dto.EnrollmentResponseDto;

public interface IEnrollmentService {
	
	EnrollmentResponseDto enrollStudent(EnrollmentRequestDto dto);

    List<EnrollmentResponseDto> getAllEnrollments();

    List<EnrollmentResponseDto> getEnrollmentsByStudentId(Long studentId);

    List<EnrollmentResponseDto> getEnrollmentsByCourseId(Long courseId);

    EnrollmentResponseDto updateAttendance(AttendanceUpdateRequestDto dto);
}
