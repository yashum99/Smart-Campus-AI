package com.smartcampus.event;
import lombok.Data;

@Data
public class AttendanceEvent {
    private Long studentId;
    private Long courseId;
    private Double attendancePercentage;
    private String message;
}
