package com.smartcampus.implservice;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.smartcampus.dto.CourseRequestDto;
import com.smartcampus.dto.CourseResponseDto;
import com.smartcampus.entiy.Course;
import com.smartcampus.exception.DuplicateCourseException;
import com.smartcampus.exception.ResourceNotFoundException;
import com.smartcampus.repository.CourseRepository;
import com.smartcampus.service.ICourseService;

@Service
public class CourseServiceImpl implements ICourseService {

	 private static final Logger log = LoggerFactory.getLogger(CourseServiceImpl.class);

	    private final CourseRepository courseRepository;
	    
	    public CourseServiceImpl(CourseRepository courseRepository) {
	    	
	    	this.courseRepository = courseRepository;
	    }
	
	@Override
	public CourseResponseDto createCourse(CourseRequestDto courseRequestDto) {
        log.info("Creating course with code: {}", courseRequestDto.getCourseCode());

        if (courseRepository.existsByCourseCode(courseRequestDto.getCourseCode())) {
            log.error("Duplicate course code found: {}", courseRequestDto.getCourseCode());
            throw new DuplicateCourseException("Course code already exists");
        }
        Course course = new Course();
        BeanUtils.copyProperties(courseRequestDto, course);

        Course savedCourse = courseRepository.save(course);

        CourseResponseDto responseDto = new CourseResponseDto();
        BeanUtils.copyProperties(savedCourse, responseDto);

        log.info("Course created successfully with id: {}", savedCourse.getId());
        return responseDto;
	}

	@Override
	@Cacheable(value = "courses", key = "#id")
	public CourseResponseDto getCourseById(Long id) {
		 log.info("Fetching course by id: {}", id);

	        Course course = courseRepository.findById(id)
	                .orElseThrow(() -> {
	                    log.error("Course not found with id: {}", id);
	                    return new ResourceNotFoundException("Course not found with id: " + id);
	                });

	        CourseResponseDto responseDto = new CourseResponseDto();
	        BeanUtils.copyProperties(course, responseDto);

	        return responseDto;
	    }

	@Override
	public List<CourseResponseDto> getAllCourses() {
		 log.info("Fetching all courses");

	        return courseRepository.findAll()
	                .stream()
	                .map(course -> {
	                    CourseResponseDto dto = new CourseResponseDto();
	                    BeanUtils.copyProperties(course, dto);
	                    return dto;
	                })
	                .toList();
	}

}
