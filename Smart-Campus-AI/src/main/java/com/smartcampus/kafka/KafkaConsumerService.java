package com.smartcampus.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.smartcampus.event.AttendanceEvent;
import com.smartcampus.event.EnrollmentEvent;

@Service
public class KafkaConsumerService {

    private static final Logger log = LoggerFactory.getLogger(KafkaConsumerService.class);

    @KafkaListener(topics = "student-enrolled-topic", groupId = "smart-campus-group")
    public void consumeEnrollmentEvent(EnrollmentEvent event) {
        log.info("Received enrollment event: studentId={}, courseId={}, message={}",
                event.getStudentId(), event.getCourseId(), event.getMessage());
    }

    @KafkaListener(topics = "attendance-updated-topic", groupId = "smart-campus-group")
    public void consumeAttendanceEvent(AttendanceEvent event) {
        log.info("Received attendance event: studentId={}, courseId={}, attendance={}, message={}",
                event.getStudentId(), event.getCourseId(),
                event.getAttendancePercentage(), event.getMessage());
    }
}
