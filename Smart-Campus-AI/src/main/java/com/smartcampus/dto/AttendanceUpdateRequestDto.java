package com.smartcampus.dto;

import lombok.Data;

@Data
public class AttendanceUpdateRequestDto {

    private Long studentId;
    private Long courseId;
    private Double attendancePercentage;
}