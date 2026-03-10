package com.saidavaas.forohub.models.dto;

import java.time.LocalDateTime;
import java.util.List;

// Estructura estándar para respuestas de error
// Se devuelve cuando ocurre una excepción en la API
public record ErrorResponse(
        String status,           // Nombre del código HTTP (ej: "NOT_FOUND")
        String mensaje,          // Descripción del error
        LocalDateTime timestamp, // Momento exacto del error
        List<String> detalles    // Lista de errores específicos (útil en validaciones)
) {
}
