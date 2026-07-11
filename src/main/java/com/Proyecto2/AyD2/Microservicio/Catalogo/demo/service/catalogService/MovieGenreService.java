package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService;

import java.util.List;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.MovieGenreDTO;

/**
 * Servicio para la gestión de relaciones entre películas y géneros.
 */
public interface MovieGenreService {

    MovieGenreDTO addGenreToMovie(MovieGenreDTO dto);


    void removeGenreFromMovie(Long id);


    List<MovieGenreDTO> getGenresByMovieId(Long movieId);
}
