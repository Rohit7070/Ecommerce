package com.example.demo.exceptionHandler;

public class ApiException extends RuntimeException {
    public ApiException(String message) {
        super(message);
    }
}

