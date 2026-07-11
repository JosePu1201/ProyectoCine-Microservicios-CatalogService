package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog;

/**
 * DTO para la relación entre película y género.
 */
public record MovieGenreDTO(Long id, Long movieId, Long genreId) {}
