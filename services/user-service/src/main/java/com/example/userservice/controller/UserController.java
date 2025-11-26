package com.example.userservice.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    @GetMapping("/hello")
    public Map<String, Object> hello() {
        Map<String, Object> response = new HashMap<>();
        response.put("service", "user-service");
        response.put("message", "Hello from user-service");
        response.put("time", Instant.now().toString());

        log.info("Handling /api/users/hello request");
        return response;
    }

    @GetMapping("/error")
    public Map<String, Object> error() {
        try {
            throw new RuntimeException("Simulated exception in user-service");
        } catch (Exception ex) {
            log.error("Error occurred in /api/users/error", ex);
        }

        Map<String, Object> response = new HashMap<>();
        response.put("service", "user-service");
        response.put("status", "ERROR_LOGGED");
        response.put("time", Instant.now().toString());
        return response;
    }
}
