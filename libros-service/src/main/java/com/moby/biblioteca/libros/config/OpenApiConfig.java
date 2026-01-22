package com.moby.biblioteca.libros.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración de Swagger/OpenAPI para el microservicio de Libros.
 * Esto mejora la presentación en Swagger UI.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI librosOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Libros Service - Biblioteca Digital")
                        .version("v1")
                        .description("Microservicio para gestionar Libros (CRUD)"));
    }
}
