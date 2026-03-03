package com.groupeisi.m2gl.mscommandes.exception;

import org.springframework.http.HttpStatus;
import java.time.LocalDateTime;

public class APIException {
    private String message;
    private HttpStatus status;
    private LocalDateTime timestamp;
    
    public APIException(String message, HttpStatus status, LocalDateTime timestamp) {
        this.message = message;
        this.status = status;
        this.timestamp = timestamp;
    }
    
    public String getMessage() {
        return message;
    }
    
    public HttpStatus getStatus() {
        return status;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
