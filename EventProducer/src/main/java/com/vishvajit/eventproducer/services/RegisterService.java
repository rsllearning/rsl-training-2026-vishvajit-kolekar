package com.vishvajit.eventproducer.services;

import com.vishvajit.eventproducer.dto.RegisterRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class RegisterService {

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    public void register(RegisterRequest request) {

        CompletableFuture<SendResult<String, Object>> result = kafkaTemplate.send("userRegistration", request);

        result.whenComplete((response, exception) -> {
            if(exception == null) {
                System.out.println("Event published successfully");
            } else {
                System.out.println("Exception encountered: "+exception.getMessage());
            }
        });
    }
}
