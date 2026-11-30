package com.example.taskmanagemant.exception.UserExceptions;

import com.example.taskmanagemant.controller.UserController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice(assignableTypes = UserController.class)
public class GlobalUserExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<UserErrorResponse> handleNotFound(UserNotFoundException ex) {
        return build(HttpStatus.NOT_FOUND, ex.getMessage(), null);
    }

    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<UserErrorResponse> handleNotFound(UserAlreadyExistsException ex) {
        return build(HttpStatus.CONFLICT, ex.getMessage(), null);
    }

    @ExceptionHandler(InvalidPasswordException.class)
    public ResponseEntity<UserErrorResponse> handleInvalidPassword(InvalidPasswordException ex) {
        return build(HttpStatus.BAD_REQUEST, ex.getMessage(), null);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<UserErrorResponse> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors()
                .forEach(e -> errors.put(e.getField(), e.getDefaultMessage()));
        return build(HttpStatus.BAD_REQUEST, "Validation failed", errors);
    }


    @ExceptionHandler(UserAlreadyDeletedException.class)
    public ResponseEntity<UserErrorResponse> handleUserDeleted(UserAlreadyDeletedException ex) {
        return build(HttpStatus.CONFLICT, ex.getMessage(), null);
    }

    @ExceptionHandler(UserAlreadyActivateException.class)
    public ResponseEntity<UserErrorResponse> handleUserAlreadyActivate(UserAlreadyActivateException ex) {
        return build(HttpStatus.CONFLICT, ex.getMessage(), null);
    }


    private ResponseEntity<UserErrorResponse> build(HttpStatus status,
                                                    String message,
                                                    Map<String, String> errors)
    {
        return ResponseEntity.status(status)
                .body(new UserErrorResponse(status.value(), message, errors, LocalDateTime.now()));
    }
}
