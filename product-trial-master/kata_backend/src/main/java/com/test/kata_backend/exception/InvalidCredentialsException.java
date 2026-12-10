package com.test.kata_backend.exception;

/** Identifiants de connexion invalides : renvoyée en 401. */
public class InvalidCredentialsException extends RuntimeException {
    public InvalidCredentialsException(String message) {
        super(message);
    }
}
