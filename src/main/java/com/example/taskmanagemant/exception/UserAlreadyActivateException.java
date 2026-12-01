package com.example.taskmanagemant.exception;

public class UserAlreadyActivateException extends RuntimeException {
    public UserAlreadyActivateException(String message) {
        super(message);
    }
}
