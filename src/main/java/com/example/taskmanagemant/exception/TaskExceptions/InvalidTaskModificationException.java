package com.example.taskmanagemant.exception.TaskExceptions;

public class InvalidTaskModificationException extends RuntimeException{
    public InvalidTaskModificationException(String message) {
        super(message);
    }
}
