package com.test.kata_backend.exception;

/** La ressource existe déjà : renvoyée en 409. */
public class ConflictException extends RuntimeException {
    public ConflictException(String message) {
        super(message);
    }
}
