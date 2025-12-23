package com.example.SpringBootApi.App.Exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler({UserNotFoundException.class, NullPointerException.class})
    public ResponseEntity<Map<String,Object>> handleIllegalArgumentException(Exception exception)
    {
        //create a response map to store the object in json format
        Map<String,Object> errorResponse=new HashMap<>();
        //add error message put this message in response
        errorResponse.put("timestamp", LocalDateTime.now());
        errorResponse.put("error","Bad request");
        errorResponse.put("message",exception.getMessage());
        errorResponse.put("status", HttpStatus.BAD_REQUEST.value());
        //https status return
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);

    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<Map<String,Object>> handleMethodNotAllowedException(Exception exception)
    {
        //create a response map to store the object in json format
        Map<String,Object> errorResponse=new HashMap<>();
        //add error message put this message in response
        errorResponse.put("timestamp", LocalDateTime.now());
        errorResponse.put("error","Method Not allowed exception");
        errorResponse.put("message",exception.getMessage());
        errorResponse.put("status", HttpStatus.METHOD_NOT_ALLOWED.value());
        //https status return
        return new ResponseEntity<>(errorResponse, HttpStatus.METHOD_NOT_ALLOWED);

    }


}
