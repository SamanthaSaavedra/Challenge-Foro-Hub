package com.saidavaas.forohub.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import com.saidavaas.forohub.models.dto.ErrorResponse;
import com.saidavaas.forohub.utils.exceptions.TopicoNoEncontradoException;

import java.time.LocalDateTime;
import java.util.List;

// @RestControllerAdvice intercepta excepciones lanzadas en cualquier controller
// En lugar de que Spring devuelva un error genérico, nosotros controlamos la respuesta
@RestControllerAdvice
public class ManejadorExcepciones {

    // Maneja errores de validación (@NotBlank, @NotNull, etc.)
    // Se activa cuando @Valid falla en algún controller
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse manejarValidacion(MethodArgumentNotValidException ex) {
        // Extraemos todos los mensajes de error de cada campo inválido
        List<String> errores = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .toList();

        return new ErrorResponse(
                HttpStatus.BAD_REQUEST.name(),
                "Error de validación en los campos",
                LocalDateTime.now(),
                errores
        );
    }

    // Maneja el caso cuando un tópico no existe
    @ExceptionHandler(TopicoNoEncontradoException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse manejarNoEncontrado(TopicoNoEncontradoException ex) {
        return new ErrorResponse(
                HttpStatus.NOT_FOUND.name(),
                ex.getMessage(),
                LocalDateTime.now(),
                List.of("El recurso solicitado no existe en la base de datos")
        );
    }

    // Maneja cualquier otra excepción no prevista
    // Es el "catch-all" para errores inesperados
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ErrorResponse manejarErrorGeneral(Exception ex) {
        return new ErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.name(),
                "Error interno del servidor",
                LocalDateTime.now(),
                List.of(ex.getClass().getSimpleName() + ": " + ex.getMessage())
        );
    }
}
