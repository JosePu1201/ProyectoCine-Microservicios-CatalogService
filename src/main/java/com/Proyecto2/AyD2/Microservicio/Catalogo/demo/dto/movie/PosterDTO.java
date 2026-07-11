package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie;

/**
 * DTO para representar un Poster.
 */
public record PosterDTO(Long id, Long movieId, String imageUrl) {
}