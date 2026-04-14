package com.smartcampus.entiy;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="CampusCourses")
@Data
public class Course {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	 

	    @Column(nullable = false)
	    private String courseName;

	    @Column(nullable = false)
	    private String trainerName;

	    @Column(nullable = false)
	    private Integer durationInWeeks;

	    @Column(nullable = false, unique = true)
	    private String courseCode;

}
