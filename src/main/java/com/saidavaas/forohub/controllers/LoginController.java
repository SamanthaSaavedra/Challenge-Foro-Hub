package com.saidavaas.forohub.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;
import com.saidavaas.forohub.models.Usuario;
import com.saidavaas.forohub.models.dto.TokenResponse;
import com.saidavaas.forohub.models.dto.UsuarioRequest;
import com.saidavaas.forohub.securities.TokenService;

// @RestController = @Controller + @ResponseBody (responde JSON automáticamente)
@RestController
@RequestMapping("/login")
@RequiredArgsConstructor
public class LoginController {

    private final TokenService tokenService;
    private final AuthenticationManager authenticationManager;

    // POST /login
    // Body: { "username": "admin", "password": "123456" }
    // Respuesta exitosa: { "token": "eyJhbGci..." }
    @PostMapping
    public ResponseEntity<TokenResponse> iniciarSesion(@RequestBody UsuarioRequest request) {

        // Creamos el token de autenticación con las credenciales recibidas
        var credenciales = new UsernamePasswordAuthenticationToken(
                request.username(),
                request.password()
        );

        // AuthenticationManager verifica las credenciales contra la BD
        // Si son incorrectas lanza BadCredentialsException automáticamente
        var autenticacion = authenticationManager.authenticate(credenciales);

        // Generamos el JWT para el usuario autenticado
        String jwt = tokenService.generarToken((Usuario) autenticacion.getPrincipal());

        return ResponseEntity.ok(new TokenResponse(jwt));
    }
}
