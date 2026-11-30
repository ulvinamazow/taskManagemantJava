package com.example.taskmanagemant.exception.UserExceptions;

public class UserAlreadyDeactiveteException extends RuntimeException{
    public UserAlreadyDeactiveteException(Integer Id) {
        super("User already deactivate exception, id: " + Id);
    }
}
