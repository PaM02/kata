package com.test.kata_backend.security.filters;

import com.test.kata_backend.config.SecurityProperties;
import com.test.kata_backend.security.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

/**
 * Lit le token "Bearer" et place l'utilisateur dans le SecurityContext (propre à chaque requête).
 * L'admin reçoit ROLE_ADMIN, ce qui permet d'utiliser @PreAuthorize("hasRole('ADMIN')").
 */
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private static final String TOKEN_PREFIX = "Bearer ";

    private final JwtService jwtService;
    private final SecurityProperties securityProperties;

    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request,
                                    @NonNull HttpServletResponse response,
                                    @NonNull FilterChain chain) throws ServletException, IOException {
        String token = extractToken(request.getHeader(HttpHeaders.AUTHORIZATION));

        // Token absent ou invalide : on ne s'authentifie pas, Spring Security renverra 401 si la route est protégée
        if (token != null && jwtService.isTokenValid(token)) {
            String email = jwtService.extractSubject(token);
            var authentication = new UsernamePasswordAuthenticationToken(email, null, authoritiesFor(email));
            SecurityContextHolder.getContext().setAuthentication(authentication);
        }

        chain.doFilter(request, response);
    }

    private List<SimpleGrantedAuthority> authoritiesFor(String email) {
        return email.equalsIgnoreCase(securityProperties.adminEmail())
                ? List.of(new SimpleGrantedAuthority("ROLE_USER"), new SimpleGrantedAuthority("ROLE_ADMIN"))
                : List.of(new SimpleGrantedAuthority("ROLE_USER"));
    }

    private String extractToken(String header) {
        return header != null && header.startsWith(TOKEN_PREFIX)
                ? header.substring(TOKEN_PREFIX.length())
                : null;
    }
}
