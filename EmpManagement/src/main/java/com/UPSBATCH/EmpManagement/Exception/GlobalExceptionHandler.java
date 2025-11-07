package com.UPSBATCH.EmpManagement.Exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFoundException(ResourceNotFoundException ex){
        String message = ex.getMessage();
        int statusCode = 404;
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(message, statusCode));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> methodArgumentNotValid(MethodArgumentNotValidException ex){
//
//        String defaultMessage = ex.getBindingResult()
//                                    .getFieldError()
//                                    .getDefaultMessage(); //this will return the most recent error

//        String message = ex.getMessage();

        List<String> list = ex.getBindingResult()
                .getAllErrors()
                .stream()
                .map(errors -> errors.getDefaultMessage())
                .toList();

        String defaultMessage = String.join("," , list);

        int statusCode = ex.getStatusCode().value();
        return ResponseEntity
                .badRequest()
                .body(new ErrorResponse(defaultMessage, statusCode));
    }
}
