package com.example.taskmanagemant.exception;

public class InvalidTaskAssignmentException extends  RuntimeException{
    public InvalidTaskAssignmentException(String message) {
        super(message);
    }
}
