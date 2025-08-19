package com.alura.ForoRest.infra.seguridad;

import com.alura.ForoRest.domain.usuario.Usuario;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.*;
import java.util.Date;

@Service
public class ServicioToken {

    @Value("${api.security.token.secret}")
    private String claveSecreta;

    public String generarToken(Usuario usuario) {
        try {
            var algoritmo = Algorithm.HMAC256(claveSecreta);
            return JWT.create()
                    .withIssuer("API ForoRest")
                    .withSubject(usuario.getUsername()) // email
                    .withExpiresAt(Date.from(fechaDeExpiracion()))
                    .sign(algoritmo);
        } catch (JWTCreationException e) {
            throw new RuntimeException("Error generando el token JWT", e);
        }
    }

    public String obtenerSubject(String tokenJWT) {
        try {
            var algoritmo = Algorithm.HMAC256(claveSecreta);
            return JWT.require(algoritmo)
                    .withIssuer("API ForoRest")
                    .build()
                    .verify(tokenJWT)
                    .getSubject();
        } catch (JWTVerificationException e) {
            throw new RuntimeException("Token inválido o expirado");
        }
    }

    private Instant fechaDeExpiracion() {
        return LocalDateTime.now().plusHours(2).toInstant(ZoneOffset.of("-04:00"));
    }
}
