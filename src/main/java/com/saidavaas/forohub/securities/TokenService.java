package com.saidavaas.forohub.securities;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.saidavaas.forohub.models.Usuario;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;

@Service
public class TokenService {

    // @Value inyecta el valor de application.properties
    // Si existe la variable de entorno JWT_SECRET, usa esa
    // Si no, usa "clave-secreta-por-defecto-cambiar-en-produccion"
    @Value("${api.security.token.secret}")
    private String claveSecreta;

    // Genera un token JWT firmado para el usuario dado
    // El token incluye: quién es el usuario (subject), cuándo vence, quién lo emitió
    public String generarToken(Usuario usuario) {
        try {
            // Algorithm.HMAC256 usa la clave secreta para firmar el token
            Algorithm algoritmo = Algorithm.HMAC256(claveSecreta);

            return JWT.create()
                    .withIssuer("forohub-api")          // Quién emite el token
                    .withSubject(usuario.getUsername())  // A quién pertenece
                    .withExpiresAt(calcularExpiracion()) // Cuándo vence
                    .sign(algoritmo);                    // Firma el token

        } catch (JWTCreationException e) {
            throw new RuntimeException("Error al generar el token JWT: " + e.getMessage(), e);
        }
    }

    // Verifica que el token sea válido y retorna el username (subject)
    // Si el token está vencido, fue alterado o es inválido, lanza excepción
    public String obtenerUsername(String token) {
        try {
            Algorithm algoritmo = Algorithm.HMAC256(claveSecreta);

            return JWT.require(algoritmo)
                    .withIssuer("forohub-api") // Debe coincidir con el issuer al crear
                    .build()
                    .verify(token)             // Verifica firma y expiración
                    .getSubject();             // Retorna el username

        } catch (JWTVerificationException e) {
            throw new RuntimeException("Token JWT inválido o expirado");
        }
    }

    // El token vence 2 horas después de ser generado
    private Instant calcularExpiracion() {
        return ZonedDateTime.now(ZoneId.of("America/Mexico_City"))
                .plusHours(2)
                .toInstant();
    }
}
