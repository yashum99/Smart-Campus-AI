package com.smartcampus.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartcampus.dto.AttendanceUpdateRequestDto;
import com.smartcampus.dto.EnrollmentRequestDto;
import com.smartcampus.dto.EnrollmentResponseDto;
import com.smartcampus.service.IEnrollmentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/enrollments")
@RequiredArgsConstructor
public class EnrollmentController {

    private final IEnrollmentService enrollmentService;

    @PostMapping("/enrollStudent")
    public ResponseEntity<EnrollmentResponseDto> enroll(@RequestBody EnrollmentRequestDto dto) {
        return new ResponseEntity<>(enrollmentService.enrollStudent(dto), HttpStatus.CREATED);
    }

    @GetMapping("/getAllEnrollments")
    public ResponseEntity<List<EnrollmentResponseDto>> getAll() {
        return ResponseEntity.ok(enrollmentService.getAllEnrollments());
    }

    @GetMapping("/getstudentEnrollment/{studentId}")
    public ResponseEntity<List<EnrollmentResponseDto>> getByStudent(@PathVariable Long studentId) {
        return ResponseEntity.ok(enrollmentService.getEnrollmentsByStudentId(studentId));
    }

    @GetMapping("/getcourseEnrollment/{courseId}")
    public ResponseEntity<List<EnrollmentResponseDto>> getByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(enrollmentService.getEnrollmentsByCourseId(courseId));
    }
    @PutMapping("/attendance")
    public ResponseEntity<EnrollmentResponseDto> updateAttendance(@RequestBody AttendanceUpdateRequestDto dto) {
        return ResponseEntity.ok(enrollmentService.updateAttendance(dto));
    }
}