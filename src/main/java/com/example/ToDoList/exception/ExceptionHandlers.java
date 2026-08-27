package com.example.ToDoList.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.server.ResponseStatusException;

@ControllerAdvice
public class ExceptionHandlers {

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ExceptionResponse>  handleException(ResponseStatusException exe)
    {
        return buildResponseEntity(exe, HttpStatus.valueOf(exe.getStatusCode().value()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse>  handleException(Exception exe)
    {
        return buildResponseEntity(exe, HttpStatus.BAD_REQUEST);
    }

    private ResponseEntity<ExceptionResponse> buildResponseEntity(Exception exe, HttpStatus status) {
    ExceptionResponse error= new ExceptionResponse();
    error.setStatus(status.value());
    error.setMessage(exe.getMessage());
    error.setTimestamp(System.currentTimeMillis());
    return new ResponseEntity<>(error,status);

    }
}
