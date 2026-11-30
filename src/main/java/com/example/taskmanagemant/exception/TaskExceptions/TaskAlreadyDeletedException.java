package com.example.taskmanagemant.exception.TaskExceptions;

public class TaskAlreadyDeletedException extends RuntimeException {
    public TaskAlreadyDeletedException(String message) {
        super(message);
    }
}
