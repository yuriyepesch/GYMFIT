package com.gymfit.config;

import com.gymfit.Usuario;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Date;

@Service
public class JwtService {

    private final SecretKey key;

    public JwtService(
            @Value("${GYMFIT_JWT_SECRET}") String secret) {

        this.key = Keys.hmacShaKeyFor(
            Base64.getDecoder().decode(secret)
        );
    }

    public String generarToken(Usuario usuario) {

        Date ahora = new Date();

        Date expiracion = new Date(
            ahora.getTime() + 8 * 60 * 60 * 1000L
        );

        return Jwts.builder()
            .subject(String.valueOf(usuario.getIdUsuario()))
            .claim("correo", usuario.getCorreo())
            .issuedAt(ahora)
            .expiration(expiracion)
            .signWith(key)
            .compact();
    }

    public int obtenerIdUsuario(String token) {

        Claims claims = Jwts.parser()
            .verifyWith(key)
            .build()
            .parseSignedClaims(token)
            .getPayload();

        return Integer.parseInt(claims.getSubject());
    }

    public boolean validarToken(String token) {

        try {
            obtenerIdUsuario(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
