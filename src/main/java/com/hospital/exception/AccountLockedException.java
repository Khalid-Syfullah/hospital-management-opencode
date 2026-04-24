package com.hospital.exception;

import org.springframework.http.HttpStatus;

public class AccountLockedException extends RuntimeException {
    private final HttpStatus status = HttpStatus.LOCKED;

    public AccountLockedException(String message) {
        super(message);
    }

    public HttpStatus getStatus() {
        return status;
    }
}