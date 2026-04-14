package com.smartcampus.dto;

import java.io.Serializable;

import lombok.Data;

@Data
public class CourseResponseDto implements Serializable {

    private Long id;
    private String courseName;
    private String trainerName;
    private Integer durationInWeeks;
    private String courseCode;
}
