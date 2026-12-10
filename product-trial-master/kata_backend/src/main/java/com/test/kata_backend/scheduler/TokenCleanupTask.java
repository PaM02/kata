package com.test.kata_backend.scheduler;

import com.test.kata_backend.security.JwtService;
import com.test.kata_backend.security.TokenStore;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TokenCleanupTask {

    private final TokenStore tokenStore;
    private final JwtService jwtService;

    /** Supprime les tokens expirés toutes les 30 minutes. */
    @Scheduled(fixedRateString = "PT30M")
    public void cleanupExpiredTokens() {
        tokenStore.removeIf(token -> !jwtService.isTokenValid(token));
    }
}
