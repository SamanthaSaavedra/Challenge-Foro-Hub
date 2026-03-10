package com.saidavaas.forohub.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

// Configura la documentación automática de Swagger UI
// Accesible en: http://localhost:8080/swagger-ui/index.html
@Configuration
@OpenAPIDefinition(info = @Info(
        title = "ForoHub API",
        version = "1.0",
        description = "API REST para gestión de tópicos en el foro. Requiere autenticación JWT."
))
// Declara el esquema de seguridad JWT para que Swagger muestre el botón "Authorize"
@SecurityScheme(
        name = "bearerAuth",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT"
)
public class SwaggerConfig {
}
