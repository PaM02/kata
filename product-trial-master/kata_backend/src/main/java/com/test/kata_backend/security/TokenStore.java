package com.test.kata_backend.security;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;

/**
 * Stockage en mémoire des tokens émis (remplace l'ancien {@code model.TokenCached} statique).
 * ConcurrentHashMap : plusieurs requêtes peuvent y accéder en même temps sans corrompre la map.
 */
@Component
public class TokenStore {

    private final Map<Integer, String> tokens = new ConcurrentHashMap<>();

    public void put(Integer tokenId, String token) {
        tokens.put(tokenId, token);
    }

    public String get(Integer tokenId) {
        return tokens.get(tokenId);
    }

    public boolean contains(Integer tokenId) {
        return tokens.containsKey(tokenId);
    }

    public void removeIf(Predicate<String> condition) {
        tokens.values().removeIf(condition);
    }
}
