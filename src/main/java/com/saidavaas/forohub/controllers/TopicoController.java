package com.saidavaas.forohub.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.saidavaas.forohub.models.Topico;
import com.saidavaas.forohub.models.dto.TopicoRequest;
import com.saidavaas.forohub.services.ITopicoService;
import com.saidavaas.forohub.utils.OrdenTipo;

// Todos los endpoints de este controller requieren token JWT (configurado en SecurityConfig)
@RestController
@RequestMapping("/topicos")
@RequiredArgsConstructor
public class TopicoController {

    private final ITopicoService topicoService;

    // POST /topicos
    // Crea un nuevo tópico
    // @Valid activa las validaciones del DTO (@NotBlank, etc.)
    // Responde 201 Created con el tópico creado
    @PostMapping
    public ResponseEntity<Topico> crear(@Valid @RequestBody TopicoRequest request) {
        Topico creado = topicoService.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    // GET /topicos/lista?pagina=0&tamano=10&orden=DESC
    // Lista todos los tópicos con paginación y orden opcional
    // @RequestParam(required = false) = el parámetro es opcional
    @GetMapping("/lista")
    public ResponseEntity<Page<Topico>> listar(
            @RequestParam(defaultValue = "0") Integer pagina,
            @RequestParam(defaultValue = "10") Integer tamano,
            @RequestParam(required = false) OrdenTipo orden) {

        // Si no se manda orden, usamos NONE por defecto
        if (orden == null) orden = OrdenTipo.NONE;

        return ResponseEntity.ok(topicoService.listarTodos(pagina, tamano, orden));
    }

    // GET /topicos/{id}
    // Busca un tópico por su ID
    // @PathVariable extrae el {id} de la URL
    @GetMapping("/{id}")
    public ResponseEntity<Topico> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(topicoService.buscarPorId(id));
    }

    // PUT /topicos/{id}
    // Actualiza todos los campos de un tópico
    @PutMapping("/{id}")
    public ResponseEntity<Topico> actualizar(@PathVariable Long id,
                                              @Valid @RequestBody TopicoRequest request) {
        return ResponseEntity.ok(topicoService.actualizar(id, request));
    }

    // DELETE /topicos/{id}
    // Elimina un tópico por ID
    // Responde 204 No Content (éxito sin cuerpo de respuesta)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        topicoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
