package com.smartcampus.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.smartcampus.event.AttendanceEvent;
import com.smartcampus.event.EnrollmentEvent;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class KafkaProducerService {

    private static final Logger log = LoggerFactory.getLogger(KafkaProducerService.class);

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishEnrollmentEvent(EnrollmentEvent event) {
        log.info("Publishing enrollment event for studentId={}, courseId={}",
                event.getStudentId(), event.getCourseId());

        kafkaTemplate.send("student-enrolled-topic", event);
    }

    public void publishAttendanceEvent(AttendanceEvent event) {
        log.info("Publishing attendance event for studentId={}, courseId={}, attendance={}",
                event.getStudentId(), event.getCourseId(), event.getAttendancePercentage());

        kafkaTemplate.send("attendance-updated-topic", event);
    }
}
