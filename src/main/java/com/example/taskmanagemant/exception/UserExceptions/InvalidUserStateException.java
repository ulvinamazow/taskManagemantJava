package com.example.taskmanagemant.exception.UserExceptions;

public class InvalidUserStateException extends RuntimeException{
    public InvalidUserStateException(String message) {
        super(message);
    }
}
