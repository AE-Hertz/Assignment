package com.example.employee.controller;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<Map<String,String>> handleNotFound(NoSuchElementException ex) {
        Map<String,String> body = new HashMap<>();
        body.put("error","Not Found");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }
}