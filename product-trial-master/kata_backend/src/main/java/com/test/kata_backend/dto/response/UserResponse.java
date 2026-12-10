package com.test.kata_backend.dto.response;

/** Utilisateur exposé par l'API : jamais de mot de passe. */
public record UserResponse(Integer id, String username, String firstname, String email) {
}
