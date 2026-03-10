package com.saidavaas.forohub.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.saidavaas.forohub.models.Topico;

// JpaRepository<Topico, Long> nos da gratis:
// - findAll(), findById(id), save(topico), deleteById(id)
// - Paginación con findAll(PageRequest)
// - Y muchos métodos más sin escribir SQL
public interface TopicoRepository extends JpaRepository<Topico, Long> {
    // Aquí puedes agregar queries personalizadas, por ejemplo:
    // List<Topico> findByCurso(String curso);
    // List<Topico> findByAutorContainingIgnoreCase(String autor);
}
