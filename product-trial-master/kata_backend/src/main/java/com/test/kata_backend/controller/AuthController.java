package com.test.kata_backend.controller;

import com.test.kata_backend.constants.Messages;
import com.test.kata_backend.dto.request.LoginRequest;
import com.test.kata_backend.dto.request.UserRequest;
import com.test.kata_backend.dto.response.LoginResponse;
import com.test.kata_backend.dto.response.MessageResponse;
import com.test.kata_backend.service.AuthService;
import com.test.kata_backend.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name = "1. Authentification", description = "Endpoints pour créer un compte utilisateur, se connecter et récupérer un token JWT pour sécuriser les autres requêtes.")
public class AuthController {

    private final AuthService authService;
    private final UserService userService;

    @PostMapping("/account")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un utilisateur")
    public MessageResponse createAccount(@Valid @RequestBody UserRequest request) {
        userService.create(request);
        return new MessageResponse(Messages.USER_CREATED);
    }

    @PostMapping("/token")
    @Operation(summary = "Se connecter à l'application")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
