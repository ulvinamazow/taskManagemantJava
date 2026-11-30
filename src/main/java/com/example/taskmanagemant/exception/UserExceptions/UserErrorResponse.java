package com.example.taskmanagemant.exception.UserExceptions;

import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
public class UserErrorResponse {
    int status;
    String message;
    Map<String, String> errors;
    LocalDateTime timestamp;

    public UserErrorResponse(int value, String message, Map<String, String> errors, LocalDateTime now) {
        this.status = value;
        this.message = message;
        this.errors = errors;
        this.timestamp = now;
    }
}
