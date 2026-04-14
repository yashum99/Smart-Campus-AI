package com.smartcampus.service;

import java.util.List;

import com.smartcampus.dto.CourseRequestDto;
import com.smartcampus.dto.CourseResponseDto;

public interface ICourseService {
	
	CourseResponseDto createCourse(CourseRequestDto courseRequestDto);

    CourseResponseDto getCourseById(Long id);

    List<CourseResponseDto> getAllCourses();

}
