package com.smartcampus.dto;

import lombok.Data;

@Data
public class AiSummaryResponseDto {
    private Long studentId;
    private String summary;
    private String riskLevel;
}