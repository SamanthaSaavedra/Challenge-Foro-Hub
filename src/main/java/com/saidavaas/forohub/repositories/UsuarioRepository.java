package com.saidavaas.forohub.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import com.saidavaas.forohub.models.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Spring Data JPA genera esta query automáticamente por convención de nombre:
    // SELECT * FROM usuario WHERE username = ?
    // Retorna UserDetails (interfaz) para que Spring Security pueda usarlo directamente
    UserDetails findByUsername(String username);
}
