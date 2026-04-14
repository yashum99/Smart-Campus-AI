package com.smartcampus.implservice;




import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.smartcampus.dto.AttendanceUpdateRequestDto;
import com.smartcampus.dto.EnrollmentRequestDto;
import com.smartcampus.dto.EnrollmentResponseDto;
import com.smartcampus.entiy.Course;
import com.smartcampus.entiy.Enrollment;
import com.smartcampus.entiy.Student;
import com.smartcampus.event.AttendanceEvent;
import com.smartcampus.event.EnrollmentEvent;
import com.smartcampus.exception.DuplicateEnrollmentException;
import com.smartcampus.exception.InvalidAttendanceException;
import com.smartcampus.exception.ResourceNotFoundException;
import com.smartcampus.kafka.KafkaProducerService;
import com.smartcampus.repository.CourseRepository;
import com.smartcampus.repository.EnrollmentRepository;
import com.smartcampus.repository.StudentRepository;
import com.smartcampus.service.IEnrollmentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EnrollmentServiceImpl implements IEnrollmentService {

    private static final Logger log = LoggerFactory.getLogger(EnrollmentServiceImpl.class);

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final KafkaProducerService kafkaProducerService;
    
    
    @Override
    public EnrollmentResponseDto enrollStudent(EnrollmentRequestDto dto) {

        Long studentId = dto.getStudentId();
        Long courseId = dto.getCourseId();

        log.info("Enroll request studentId={}, courseId={}", studentId, courseId);

      
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> {
                    log.error("Student not found {}", studentId);
                    return new ResourceNotFoundException("Student not found: " + studentId);
                });

       
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> {
                    log.error("Course not found {}", courseId);
                    return new ResourceNotFoundException("Course not found: " + courseId);
                });

        
        if (enrollmentRepository.existsByStudent_IdAndCourse_Id(studentId, courseId)) {
            log.error("Duplicate enrollment studentId={}, courseId={}", studentId, courseId);
            throw new DuplicateEnrollmentException("Student already enrolled in this course");
        }

       
        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setAttendancePercentage(0.0);

        Enrollment saved = enrollmentRepository.save(enrollment);

        EnrollmentEvent event = new EnrollmentEvent();
        event.setStudentId(studentId);
        event.setCourseId(courseId);
        event.setMessage("Student enrolled successfully");

        kafkaProducerService.publishEnrollmentEvent(event);

        return mapToDto(saved);
    }

    @Override
    public List<EnrollmentResponseDto> getAllEnrollments() {

        return enrollmentRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public List<EnrollmentResponseDto> getEnrollmentsByStudentId(Long studentId) {

        return enrollmentRepository.findByStudent_Id(studentId)
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public List<EnrollmentResponseDto> getEnrollmentsByCourseId(Long courseId) {

        return enrollmentRepository.findByCourse_Id(courseId)
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    
   
    

	@Override
	public EnrollmentResponseDto updateAttendance(AttendanceUpdateRequestDto dto) {
		Long studentId = dto.getStudentId();
	    Long courseId = dto.getCourseId();
	    Double attendance = dto.getAttendancePercentage();

	    log.info("Updating attendance for studentId={}, courseId={}, attendance={}",
	            studentId, courseId, attendance);

	    if (attendance == null || attendance < 0 || attendance > 100) {
	        log.error("Invalid attendance value: {}", attendance);
	        throw new InvalidAttendanceException("Attendance must be between 0 and 100");
	    }

	    Enrollment enrollment = enrollmentRepository.findByStudent_IdAndCourse_Id(studentId, courseId)
	            .orElseThrow(() -> {
	                log.error("Enrollment not found for studentId={} and courseId={}", studentId, courseId);
	                return new ResourceNotFoundException(
	                        "Enrollment not found for studentId " + studentId + " and courseId " + courseId
	                );
	            });

	    enrollment.setAttendancePercentage(attendance);

	    Enrollment updatedEnrollment = enrollmentRepository.save(enrollment);

	    AttendanceEvent event = new AttendanceEvent();
	    event.setStudentId(studentId);
	    event.setCourseId(courseId);
	    event.setAttendancePercentage(attendance);
	    event.setMessage("Attendance updated successfully");

	    kafkaProducerService.publishAttendanceEvent(event);
	    
	    log.info("Attendance updated successfully for enrollmentId={}", updatedEnrollment.getId());

	    return mapToDto(updatedEnrollment);
	}
	 private EnrollmentResponseDto mapToDto(Enrollment enrollment) {
	        EnrollmentResponseDto dto = new EnrollmentResponseDto();
	        dto.setId(enrollment.getId());
	        dto.setStudentId(enrollment.getStudent().getId());
	        dto.setCourseId(enrollment.getCourse().getId());
	        dto.setAttendancePercentage(enrollment.getAttendancePercentage());
	        return dto;
	}
}