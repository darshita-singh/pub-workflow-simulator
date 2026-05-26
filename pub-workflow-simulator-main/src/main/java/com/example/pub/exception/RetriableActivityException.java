package com.example.pub.exception;

public class RetriableActivityException extends RuntimeException {

    public RetriableActivityException(String message, Throwable cause) {
        super(message, cause);
    }

    public RetriableActivityException(String message) {
        super(message);
    }

    public RetriableActivityException(Throwable cause) {
        super(cause);
    }
}
