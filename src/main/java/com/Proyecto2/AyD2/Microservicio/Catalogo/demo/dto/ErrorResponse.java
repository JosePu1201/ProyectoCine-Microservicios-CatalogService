package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto;

import java.time.LocalDateTime;

/**
 * DTO para respuestas de error estandarizadas.
 */
public record ErrorResponse(
    String message,
    LocalDateTime timestamp
) {}
