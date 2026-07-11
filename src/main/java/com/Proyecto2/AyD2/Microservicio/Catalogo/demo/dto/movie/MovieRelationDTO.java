package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie;

/**
 * DTO para la relación entre películas.
 * @param id Identificador de la relación.
 * @param movieId Identificador de la película origen.
 * @param relatedMovieId Identificador de la película relacionada.
 * @param relationTypeId Identificador del tipo de relación.
 */
public record MovieRelationDTO(
    Long id,
    Long movieId,
    Long relatedMovieId,
    Long relationTypeId
) {}
