package com.saidavaas.forohub.services;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.saidavaas.forohub.repositories.UsuarioRepository;

// UserDetailsService es la interfaz que Spring Security usa para cargar usuarios
// Al implementarla, Spring sabe cómo buscar el usuario durante la autenticación
@Service
@RequiredArgsConstructor
public class AutenticacionService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    // Spring Security llama a este método automáticamente cuando alguien intenta hacer login
    // Recibe el username del request y debe retornar el UserDetails del usuario
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserDetails usuario = usuarioRepository.findByUsername(username);

        if (usuario == null) {
            throw new UsernameNotFoundException("Usuario no encontrado: " + username);
        }

        return usuario;
    }
}
