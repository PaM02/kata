package com.test.kata_backend.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import java.util.concurrent.ThreadLocalRandom;

@Service
@RequiredArgsConstructor
public class JwtService {

    private static final Duration TOKEN_VALIDITY = Duration.ofHours(1);
    private static final String TOKEN_ID_CLAIM = "tokenId";

    // Clé secrète générée au démarrage : les tokens ne survivent pas à un redémarrage
    private static final SecretKey SIGNING_KEY = Jwts.SIG.HS512.key().build();

    private final TokenStore tokenStore;

    public String generateToken(String email) {
        Integer tokenId = generateNewTokenId();
        Instant now = Instant.now();

        String token = Jwts.builder()
                .subject(email)
                .claim(TOKEN_ID_CLAIM, tokenId)
                .issuedAt(Date.from(now))
                .expiration(Date.from(now.plus(TOKEN_VALIDITY)))
                .signWith(SIGNING_KEY)
                .compact();

        tokenStore.put(tokenId, token);
        return token;
    }

    /** Valide signature, expiration et présence dans le store. Ne lève jamais d'exception. */
    public boolean isTokenValid(String token) {
        try {
            Integer tokenId = extractAllClaims(token).get(TOKEN_ID_CLAIM, Integer.class);
            return token.equals(tokenStore.get(tokenId));
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    public String extractSubject(String token) {
        return extractAllClaims(token).getSubject();
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parser().verifyWith(SIGNING_KEY).build().parseSignedClaims(token).getPayload();
    }

    private Integer generateNewTokenId() {
        Integer newId;
        do {
            newId = ThreadLocalRandom.current().nextInt(1, Integer.MAX_VALUE);
        } while (tokenStore.contains(newId));
        return newId;
    }
}
