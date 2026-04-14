package com.smartcampus.implservice;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.smartcampus.dto.StudentRequestDto;
import com.smartcampus.dto.StudentResponseDto;
import com.smartcampus.entiy.Student;
import com.smartcampus.exception.DuplicateEmailException;
import com.smartcampus.exception.ResourceNotFoundException;
import com.smartcampus.repository.StudentRepository;
import com.smartcampus.service.IStudentService;

@Service
public class StudentServiceimpl implements IStudentService {

	private static final Logger log = LoggerFactory.getLogger(StudentServiceimpl.class);
	
	private final StudentRepository repository;
	
	public StudentServiceimpl(StudentRepository repository) {
		
		this.repository = repository;
	}
	
	
	@Override
	public StudentResponseDto createStudent(StudentRequestDto requestDto) {
		
        log.info("Creating student with email: {}", requestDto.getEmail());

		
		if(repository.existsByEmail(requestDto.getEmail()))
		{
            log.error("Duplicate email found: {}", requestDto.getEmail());
			throw new DuplicateEmailException("Email already exixts");
		}
		Student student = new Student();
		BeanUtils.copyProperties(requestDto, student);
		  
		Student savedStudent = repository.save(student);
	
		StudentResponseDto responseDto = new StudentResponseDto();
		BeanUtils.copyProperties(savedStudent, responseDto);
		
        log.info("Student created successfully with id: {}", savedStudent.getId());
		
        return responseDto;
		
	}


  
	@Override
	@Cacheable(value = "students", key = "#id")
	public StudentResponseDto getStudentById(Long id) {
		log.info("Fetching student by id: {}",id);
		
		Student student = repository.findById(id).orElseThrow(()->{
		
			log.error("Student not found with id: {}",id);
			return new ResourceNotFoundException("Student not found with id: " + id);
			
		});
		
		StudentResponseDto responseDto = new StudentResponseDto();
		BeanUtils.copyProperties(student, responseDto);
		
		return responseDto;
	}


	@Override
	public List<StudentResponseDto> getAllStudents() {
		 log.info("Fetching all students");

	        List<StudentResponseDto> studentlist = repository.findAll()
	                .stream()
	                .map(student -> {
	                    StudentResponseDto dto = new StudentResponseDto();
	                    BeanUtils.copyProperties(student, dto);
	                    return dto;
	                })
	                .toList();
	        
	        return studentlist;
	}

}
