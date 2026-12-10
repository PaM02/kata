package com.test.kata_backend.service;

import com.test.kata_backend.constants.Messages;
import com.test.kata_backend.dto.request.LoginRequest;
import com.test.kata_backend.dto.response.LoginResponse;
import com.test.kata_backend.exception.InvalidCredentialsException;
import com.test.kata_backend.repository.UsersRepository;
import com.test.kata_backend.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsersRepository usersRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    /**
     * Même message que l'e-mail ou le mot de passe soit faux :
     * on ne révèle pas quels e-mails sont inscrits.
     */
    public LoginResponse login(LoginRequest request) {
        return usersRepository.findByEmail(request.email())
                .filter(user -> passwordEncoder.matches(request.password(), user.getPassword()))
                .map(user -> new LoginResponse(jwtService.generateToken(user.getEmail()), user.getId()))
                .orElseThrow(() -> new InvalidCredentialsException(Messages.INVALID_CREDENTIALS));
    }
}
