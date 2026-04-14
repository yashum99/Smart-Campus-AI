package com.smartcampus.implservice;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.smartcampus.ai.OllamaRequest;
import com.smartcampus.ai.OllamaResponse;
import com.smartcampus.dto.AiSummaryResponseDto;
import com.smartcampus.entiy.Enrollment;
import com.smartcampus.entiy.Student;
import com.smartcampus.exception.ResourceNotFoundException;
import com.smartcampus.repository.EnrollmentRepository;
import com.smartcampus.repository.StudentRepository;
import com.smartcampus.service.IAiService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AiServiceImpl implements IAiService {
	
	private static final Logger log = LoggerFactory.getLogger(AiServiceImpl.class);
	   private final StudentRepository studentRepository;
	    private final EnrollmentRepository enrollmentRepository;
	    private final RestTemplate restTemplate;
	    
	    @Value("${ai.api.url}")
	    private String aiApiUrl;

	    @Value("${ai.model}")
	    private String aiModel;

		/*
		 * @Value("${openai.model}") private String model;
		 */

	@Override
	public AiSummaryResponseDto generateStudentSummary(Long studentId) {
		Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + studentId));

        List<Enrollment> enrollments = enrollmentRepository.findByStudent_Id(studentId);

        if (enrollments.isEmpty()) {
            throw new ResourceNotFoundException("No enrollments found for student id: " + studentId);
        }

        StringBuilder courseInfo = new StringBuilder();
        double totalAttendance = 0.0;

        for (Enrollment enrollment : enrollments) {
            String courseName = enrollment.getCourse().getCourseName();
            Double attendance = enrollment.getAttendancePercentage() != null
                    ? enrollment.getAttendancePercentage()
                    : 0.0;

            totalAttendance += attendance;

            courseInfo.append("Course: ")
                    .append(courseName)
                    .append(", Attendance: ")
                    .append(attendance)
                    .append("%\n");
        }

        double avgAttendance = totalAttendance / enrollments.size();

        String riskLevel;
        if (avgAttendance < 50) {
            riskLevel = "HIGH";
        } else if (avgAttendance < 75) {
            riskLevel = "MEDIUM";
        } else {
            riskLevel = "LOW";
        }

        String prompt = buildPrompt(student, courseInfo.toString(), avgAttendance);

        String aiText = callOllama(prompt);

        AiSummaryResponseDto responseDto = new AiSummaryResponseDto();
        responseDto.setStudentId(studentId);
        responseDto.setSummary(aiText);
        responseDto.setRiskLevel(riskLevel);

        return responseDto;
	}
	
	private String buildPrompt(Student student, String courseInfo, double avgAttendance) {
	    return """
	            You are an academic advisor for a smart campus system.
	            Generate a short student performance summary in 4-6 lines.

	            Student details:
	            Name: %s
	            Department: %s

	            Course attendance details:
	            %s

	            Average attendance: %.2f%%

	            Rules:
	            - If average attendance is 75%% or above, describe performance as good.
	            - If average attendance is between 50%% and 74%%, describe risk as medium.
	            - If average attendance is below 50%%, describe risk as high.
	            - Do not give negative advice when attendance is already high.
	            - Keep the summary realistic and concise.
	            """.formatted(
	            student.getName(),
	            student.getDepartment(),
	            courseInfo,
	            avgAttendance
	    );
	}

	private String callOllama(String prompt) {

	    log.info("Calling Ollama for AI response");

	    OllamaRequest request = new OllamaRequest();
	    request.setModel(aiModel);
	    request.setPrompt(prompt);
	    request.setStream(false);

	    HttpHeaders headers = new HttpHeaders();
	    headers.setContentType(MediaType.APPLICATION_JSON);

	    HttpEntity<OllamaRequest> entity = new HttpEntity<>(request, headers);

	    ResponseEntity<OllamaResponse> response = restTemplate.exchange(
	            aiApiUrl,
	            HttpMethod.POST,
	            entity,
	            OllamaResponse.class
	    );

	    if (response.getBody() == null || response.getBody().getResponse() == null) {
	        throw new RuntimeException("Invalid response from Ollama");
	    }

	    return response.getBody().getResponse();
	}

}
