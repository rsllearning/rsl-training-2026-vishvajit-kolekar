package com.vishvajit.emailservice.service;

import com.vishvajit.emailservice.dto.RegisterRequest;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ConsumerEmailService {

    @KafkaListener(topics = "userRegistration")
    public void sendEmail(RegisterRequest request) {
        System.out.println("Sending Welcome Email to "+request.getName ()+" at "+request.getEmail());
    }
}
