package com.banking.notification.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class EmployeeCreatedListener {

    private static final Logger log = LoggerFactory.getLogger(EmployeeCreatedListener.class);

    @KafkaListener(topics = "employee.created")
    public void onEmployeeCreated(String email) {
        log.info("Sending welcome notification to {}", email);
    }
}
