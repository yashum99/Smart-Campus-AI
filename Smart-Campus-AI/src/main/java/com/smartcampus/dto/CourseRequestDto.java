package com.smartcampus.dto;

import lombok.Data;

@Data
public class CourseRequestDto  {

    private String courseName;
    private String trainerName;
    private Integer durationInWeeks;
    private String courseCode;
}