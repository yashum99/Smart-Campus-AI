package com.smartcampus.service;

import com.smartcampus.dto.AiSummaryResponseDto;

public interface IAiService {

	AiSummaryResponseDto generateStudentSummary(Long studentId);
	}
	

