package com.hospital.exception;

import org.springframework.http.HttpStatus;

public class InsufficientStockException extends RuntimeException {
    private final HttpStatus status = HttpStatus.UNPROCESSABLE_ENTITY;

    public InsufficientStockException(String message) {
        super(message);
    }

    public HttpStatus getStatus() {
        return status;
    }
}