package com.saidavaas.forohub.securities;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import com.saidavaas.forohub.repositories.UsuarioRepository;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class FiltroAutenticacion extends OncePerRequestFilter {

    private final TokenService tokenService;
    private final UsuarioRepository usuarioRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String token = extraerToken(request);

        // Si hay token, intentamos validarlo
        // Si el token es inválido simplemente lo ignoramos y seguimos
        // Spring Security rechazará el request si el endpoint requiere autenticación
        if (token != null) {
            try {
                String username = tokenService.obtenerUsername(token);
                var usuario = usuarioRepository.findByUsername(username);
                if (usuario != null) {
                    var autenticacion = new UsernamePasswordAuthenticationToken(
                            usuario, null, usuario.getAuthorities()
                    );
                    SecurityContextHolder.getContext().setAuthentication(autenticacion);
                }
            } catch (Exception e) {
                // Token inválido o expirado - simplemente no autenticamos
                // No lanzamos excepción para no bloquear rutas públicas
                SecurityContextHolder.clearContext();
            }
        }

        filterChain.doFilter(request, response);
    }

    private String extraerToken(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            return authHeader.substring(7);
        }
        return null;
    }
}
