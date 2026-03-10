package com.saidavaas.forohub.models.dto;

import jakarta.validation.constraints.NotBlank;

// DTO = Data Transfer Object
// Es el objeto que recibe la API en el cuerpo del request (JSON)
// Al usar "record", Java genera automáticamente constructor, getters, equals y toString
// Las anotaciones de validación se activan cuando usas @Valid en el controller

public record TopicoRequest(

        // @NotBlank rechaza: null, "", "   " (solo espacios)
        @NotBlank(message = "El título no puede estar vacío")
        String titulo,

        @NotBlank(message = "El mensaje no puede estar vacío")
        String mensaje,

        @NotBlank(message = "El autor no puede estar vacío")
        String autor,

        @NotBlank(message = "El curso no puede estar vacío")
        String curso
) {
}
