package com.hotelparaiso.sistema_hotelero.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtUtil {

    private final SecretKey clave = Keys.hmacShaKeyFor(
            "hotel-paraiso-clave-secreta-muy-larga-2026".getBytes(StandardCharsets.UTF_8));

    public static final long EXPIRACION_MS = 1000 * 60 * 30; // 30 minutos

    public String generarToken(String username) {
        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + EXPIRACION_MS))
                .signWith(clave)
                .compact();
    }

    public String obtenerUsuario(String token) {
        return Jwts.parser().verifyWith(clave).build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }
}