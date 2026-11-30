package com.example.taskmanagemant.exception.UserExceptions;

class UserAlreadyDeletedException extends RuntimeException {
    public UserAlreadyDeletedException(String message) {
        super(message);
    }
}
