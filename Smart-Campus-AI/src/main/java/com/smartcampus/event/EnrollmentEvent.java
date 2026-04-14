package com.smartcampus.event;

import lombok.Data;

@Data
public class EnrollmentEvent {
    private Long studentId;
    private Long courseId;
    private String message;
}