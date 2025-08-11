package com.lts.ecommerce.productservice.exceptions.handler;


import com.fasterxml.jackson.databind.ObjectReader;
import com.lts.ecommerce.productservice.exceptions.DuplicateElementException;
import com.lts.ecommerce.productservice.exceptions.ElementNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> handleValidationException(MethodArgumentNotValidException exception){
        var response = new LinkedHashMap<String,Object>();
        var errors = new LinkedHashMap<String,String>();

        exception.getBindingResult().getFieldErrors().forEach(fieldError -> errors.put(fieldError.getField(),fieldError.getDefaultMessage()));

        response.put("ERROR",true);
        response.put("SUCCESS",false);
        response.put("ERROR_MESSAGE",exception.getMessage());
        response.put("ERRORS",errors);
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ElementNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleElementNotFoundException(ElementNotFoundException exception){
        var response = new LinkedHashMap<String,Object>();
        response.put("ERROR",true);
        response.put("SUCCESS",false);
        response.put("ERROR_MESSAGE",exception.getMessage());
        response.put("ERRORS",exception.getStackTrace());
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);

    }

    @ExceptionHandler(DuplicateElementException.class)
    public ResponseEntity<Map<String, Object>> handleDuplicateElementException(DuplicateElementException exception){
        var response = new LinkedHashMap<String,Object>();
        response.put("ERROR",true);
        response.put("SUCCESS",false);
        response.put("ERROR_MESSAGE",exception.getMessage());
        response.put("ERRORS",exception.getStackTrace());
        return new ResponseEntity<>(response, HttpStatus.FOUND);

    }
}
