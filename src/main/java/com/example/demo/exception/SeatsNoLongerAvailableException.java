package com.example.demo.exception;

public class SeatsNoLongerAvailableException extends RuntimeException {
    public SeatsNoLongerAvailableException(String message) {
        super(message);
    }
}
