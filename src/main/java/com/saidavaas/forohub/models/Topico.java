package com.saidavaas.forohub.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

// @Entity le dice a JPA que esta clase representa una tabla en la BD
// @Table(name = "topico") indica el nombre exacto de la tabla
@Entity
@Table(name = "topico")
@Getter          // Lombok genera todos los getters automáticamente
@Setter          // Lombok genera todos los setters automáticamente
@AllArgsConstructor  // Lombok genera constructor con todos los campos
@NoArgsConstructor   // Lombok genera constructor vacío (requerido por JPA)
public class Topico {

    // @Id marca este campo como llave primaria
    // @GeneratedValue con IDENTITY usa el AUTO_INCREMENT de MySQL
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // @Column(nullable = false) equivale a NOT NULL en la BD
    @Column(nullable = false)
    private String titulo;

    // @Lob permite almacenar texto largo (tipo TEXT en MySQL)
    @Lob
    @Column(nullable = false)
    private String mensaje;

    // Se llena automáticamente antes de insertar (ver @PrePersist)
    private LocalDateTime fechaCreacion;

    private String status;
    private String autor;
    private String curso;

    // @PrePersist se ejecuta automáticamente ANTES de que JPA inserte el registro
    // Así no tienes que pasar la fecha manualmente al crear un tópico
    @PrePersist
    public void asignarFechaCreacion() {
        this.fechaCreacion = LocalDateTime.now();
    }
}
