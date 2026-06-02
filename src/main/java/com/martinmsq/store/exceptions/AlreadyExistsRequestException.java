package com.martinmsq.store.exceptions;

public class AlreadyExistsRequestException extends RuntimeException {
    public AlreadyExistsRequestException(String message) {
        super(message);
    }
}
