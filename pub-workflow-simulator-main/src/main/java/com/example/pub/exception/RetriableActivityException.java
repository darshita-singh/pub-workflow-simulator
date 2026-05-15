package com.example.pub.exception;

import java.io.IOException;

public class RetriableActivityException extends RuntimeException {

    public RetriableActivityException(String message) {
        super(message);
    }

    public RetriableActivityException(String message, IOException cause) {
        super(message, cause);
    }
}
