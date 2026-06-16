package com.example.pub.exception;

import java.io.Serial;

public class RetriableActivityException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    public RetriableActivityException(String message, Throwable cause) {
        super(message, cause);
    }
}
