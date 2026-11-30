package com.example.taskmanagemant.exception.TaskExceptions;

public class InvalidTaskAssignmentException extends  RuntimeException{
    public InvalidTaskAssignmentException(String message) {
        super(message);
    }
}
