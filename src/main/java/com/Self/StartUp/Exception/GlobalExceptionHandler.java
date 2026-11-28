package com.Self.StartUp.Exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ShopOwnerRegisterException.class)
    public ResponseEntity<Map<String, String>> handleDuplicateResource(ShopOwnerRegisterException ex) {
        Map<String, String> response = new HashMap<>();
        response.put("message", ex.getMessage());

        System.out.println("Validation blocked duplicate entry: " + ex.getMessage());

        return new ResponseEntity<>(response, HttpStatus.CONFLICT); // 409 Conflict
    }
    
    
    @ExceptionHandler(ShopException.class)
    public ResponseEntity<Map<String, Object>> handleShopException(ShopException ex) {
        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("timestamp", LocalDateTime.now());
        errorResponse.put("status", ex.getStatus().value());
        errorResponse.put("message", ex.getMessage());

        return new ResponseEntity<>(errorResponse, ex.getStatus());
    }
    
    @ExceptionHandler(ShopTableException.class)
    public ResponseEntity<Map<String, Object>> handleShopTableException(ShopTableException ex) {
        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("timestamp", LocalDateTime.now());
        errorResponse.put("status", ex.getStatus().value());
        errorResponse.put("message", ex.getMessage());

        return new ResponseEntity<>(errorResponse, ex.getStatus());
    }


    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, String>> handleDatabaseConflict(DataIntegrityViolationException ex) {
        Map<String, String> response = new HashMap<>();
        String errorMsg = ex.getMostSpecificCause().getMessage();

        if (errorMsg != null && errorMsg.contains("Duplicate entry")) {
            if (errorMsg.contains("shop_id")) {
                response.put("message", "Table number already exists for this shop.");
            } else {
                response.put("message", "Duplicate email or mobile number.");
            }
            return new ResponseEntity<>(response, HttpStatus.CONFLICT); // 409
        }

        response.put("message", "Invalid ID or missing required fields.");
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST); // 400
    }
}
