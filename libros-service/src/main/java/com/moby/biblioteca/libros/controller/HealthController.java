package com.moby.biblioteca.libros.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Endpoint simple para verificar que el microservicio está activo.
 */
@RestController
public class HealthController {

    @GetMapping("/health")
    public String health() {
        return "libros-service OK";
    }
}
