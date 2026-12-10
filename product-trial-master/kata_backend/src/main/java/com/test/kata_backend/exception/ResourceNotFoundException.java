package com.test.kata_backend.exception;

/** Ressource introuvable : renvoyée en 404. */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
