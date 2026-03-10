package com.saidavaas.forohub;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.saidavaas.forohub.models.Usuario;
import com.saidavaas.forohub.repositories.UsuarioRepository;

@SpringBootApplication
@RequiredArgsConstructor
public class ForoHubApplication implements CommandLineRunner {

    private final PasswordEncoder passwordEncoder;
    private final UsuarioRepository usuarioRepository;

    public static void main(String[] args) {
        SpringApplication.run(ForoHubApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // Crea el usuario al arrancar (H2 es en memoria, se borra al reiniciar)
        var user = new Usuario();
        user.setUsername("saidavaas");
        user.setPassword(passwordEncoder.encode("password"));
        usuarioRepository.save(user);
        System.out.println(">>> Usuario creado. Login: saidavaas / password");
    }
}
