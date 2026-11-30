package com.example.taskmanagemant.exception.UserExceptions;

public class UserAlreadyActivateException extends RuntimeException {
    public UserAlreadyActivateException(String message) {
        super(message);
    }
}
