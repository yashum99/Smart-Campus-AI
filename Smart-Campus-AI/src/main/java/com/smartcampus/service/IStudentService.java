package com.smartcampus.service;

import java.util.List;

import com.smartcampus.dto.StudentRequestDto;
import com.smartcampus.dto.StudentResponseDto;

public interface IStudentService {
	
	StudentResponseDto createStudent(StudentRequestDto studentRequestDto);

    StudentResponseDto getStudentById(Long id);

    List<StudentResponseDto> getAllStudents();

}
