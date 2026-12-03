package com.vishvajit.auditservice.service;

import com.vishvajit.auditservice.dto.RegisterRequest;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ConsumerAuditService {

    @KafkaListener(topics = "userRegistration")
    public void consumer(RegisterRequest request) {
        System.out.println(request.getName()+" signed up at "+System.currentTimeMillis());
    }
}
