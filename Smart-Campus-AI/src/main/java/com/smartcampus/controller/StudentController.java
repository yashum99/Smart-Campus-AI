package com.smartcampus.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartcampus.dto.StudentRequestDto;
import com.smartcampus.dto.StudentResponseDto;
import com.smartcampus.service.IStudentService;

@RestController
@RequestMapping("/students")
public class StudentController {
	
	private final IStudentService studentService;
	
	public StudentController(IStudentService studentService) {
		
		this.studentService = studentService;
	}

	@PostMapping("/create")
	public ResponseEntity<StudentResponseDto> createStudent(@RequestBody StudentRequestDto studentRequestDto){
		
		
		 StudentResponseDto responseDto = studentService.createStudent(studentRequestDto);
		 return new ResponseEntity<StudentResponseDto>(responseDto, HttpStatus.CREATED);
		
	}
	
	@GetMapping("/getByid/{id}")
	public ResponseEntity<StudentResponseDto> getStudentById(@PathVariable Long id)
	{
		StudentResponseDto studentById = studentService.getStudentById(id);
		
		return ResponseEntity.ok(studentById);
	}
	
	@GetMapping("/allStudents")
    public ResponseEntity<List<StudentResponseDto>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }
}
