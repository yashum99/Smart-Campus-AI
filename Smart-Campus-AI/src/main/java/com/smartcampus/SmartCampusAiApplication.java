package com.smartcampus;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class SmartCampusAiApplication {

	public static void main(String[] args) {
		SpringApplication.run(SmartCampusAiApplication.class, args);
	}

}
