package com.smartcampus.dto;

import lombok.Data;

@Data
public class EnrollmentResponseDto {

    private Long id;
    private Long studentId;
    private Long courseId;
    private Double attendancePercentage;
}
