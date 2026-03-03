package com.groupeisi.m2gl.msproduits.exception;

import org.springframework.http.HttpStatus;

public class RequestException extends RuntimeException {
    private HttpStatus status;
    
    public RequestException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }
    
    public HttpStatus getStatus() {
        return status;
    }
}
