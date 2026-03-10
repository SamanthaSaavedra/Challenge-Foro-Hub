package com.saidavaas.forohub.models.dto;

// Lo que la API devuelve al hacer login exitoso
// El cliente debe guardar este token y mandarlo en cada request
// en el header: Authorization: Bearer <token>
public record TokenResponse(
        String token
) {
}
