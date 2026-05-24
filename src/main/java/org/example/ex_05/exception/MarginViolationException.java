package org.example.ex_05.exception;

public class MarginViolationException extends RuntimeException {
    public MarginViolationException(String message) {
        super(message);
    }
}

