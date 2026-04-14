package com.smartcampus.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartcampus.dto.AiSummaryResponseDto;
import com.smartcampus.service.IAiService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/ai")
@RequiredArgsConstructor
public class AiController {

    private final IAiService aiService;

    @GetMapping("/students/{studentId}/summary")
    public ResponseEntity<AiSummaryResponseDto> getStudentSummary(@PathVariable Long studentId) {
        return ResponseEntity.ok(aiService.generateStudentSummary(studentId));
    }
}