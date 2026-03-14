package com.beanhub.setup_service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Object> handleNotFoundException(NotFoundException e) {
        System.out.println("GlobalExceptionHandler caught NotFoundException!");
        logger.error("Not found: {}", e);
        return getErrorMessageRequest(HttpStatus.NOT_FOUND, e);
    }

    private ResponseEntity<Object> getErrorMessageRequest(HttpStatus httpStatus, Exception e) {
        return new ResponseEntity<>(ErrorMessage.builder().message(e.getMessage()).build(), httpStatus);
    }
}