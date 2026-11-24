package com.example.taskmanagemant.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.Map;

public class UserErrorResponse {
    int status;
    String message;
    Map<String, String> errors;
    LocalDateTime timestamp;

    public UserErrorResponse(int value, String message, Map<String, String> errors, LocalDateTime now) {


    }
}
