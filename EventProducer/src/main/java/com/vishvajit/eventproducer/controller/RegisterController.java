package com.vishvajit.eventproducer.controller;

import com.vishvajit.eventproducer.dto.RegisterRequest;
import com.vishvajit.eventproducer.services.RegisterService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/register")
public class RegisterController {

    private final RegisterService registerService;

    public RegisterController(RegisterService registerService) {
        this.registerService = registerService;
    }

    @PostMapping
    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
        registerService.register(request);

        return ResponseEntity.ok().body("User registered successfully");
    }
}
