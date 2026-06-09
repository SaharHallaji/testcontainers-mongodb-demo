package com.testcontainers.practice.demo.exception;




public class DatabaseOperationException extends RuntimeException {

    @SuppressWarnings("unused")
    public DatabaseOperationException(String message) {
        super(message);
    }

    public DatabaseOperationException(String message, Throwable cause) {
        super(message, cause);
    }
}