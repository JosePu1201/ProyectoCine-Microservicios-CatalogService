package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog;

/**
 * DTO para la relación entre película y lenguaje.
 */
public record MovieLanguageDTO(Long id, Long movieId, Long languageId) {}
