package com.smartcampus.dto;

import java.io.Serializable;

import lombok.Data;

@Data
public class StudentResponseDto implements Serializable {
    private Long id;
    private String name;
    private String email;
    private String department;
}