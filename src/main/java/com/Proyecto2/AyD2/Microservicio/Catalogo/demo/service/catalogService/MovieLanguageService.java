package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService;

import java.util.List;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.MovieLanguageDTO;

/**
 * Servicio para la gestión de relaciones entre películas y lenguajes.
 */
public interface MovieLanguageService {
    /**
     */
    MovieLanguageDTO addLanguageToMovie(MovieLanguageDTO dto);

    /**
     */
    void removeLanguageFromMovie(Long id);

    /**
     * Obtiene los lenguajes asociados a una película.
     */
    List<MovieLanguageDTO> getLanguagesByMovieId(Long movieId);
}
