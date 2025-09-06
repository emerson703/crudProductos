package com.example.ejercicio.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<Map<String, Object>> handlerBadRequest(BadRequestException badRequestException){
        Map<String, Object> Body = new LinkedHashMap<>();
        Body.put("timestamp", LocalDateTime.now().toLocalDate().toString());
        Body.put("status", HttpStatus.BAD_REQUEST.value());
        Body.put("error","Mala peticion");
        Body.put("message", badRequestException.getMessage());
        return new ResponseEntity<>(Body, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(ResourceNotFounException.class)
    public ResponseEntity<Map<String, Object>> handleNotFound(ResourceNotFounException ex){
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("Status", HttpStatus.NOT_FOUND.value());
        body.put("eror","Not Found");
        body.put("message", ex.getMessage());
        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }
}
