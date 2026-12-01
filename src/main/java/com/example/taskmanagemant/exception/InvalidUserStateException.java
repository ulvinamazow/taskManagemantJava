package com.example.taskmanagemant.exception;

public class InvalidUserStateException extends RuntimeException{
    public InvalidUserStateException(String message) {
        super(message);
    }
}
