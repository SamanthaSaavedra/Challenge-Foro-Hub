package com.saidavaas.forohub.models.dto;

// DTO para recibir credenciales de login
// Solo necesita username y password
public record UsuarioRequest(
        String username,
        String password
) {
}
