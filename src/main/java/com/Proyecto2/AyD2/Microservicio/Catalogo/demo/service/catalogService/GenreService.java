package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService;

import java.util.List;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.GenreDTO;

/**
 * Interfaz para la gestión de géneros en el catálogo de películas.
 */
public interface GenreService {

    GenreDTO getGenreById(Long id);


    List<GenreDTO> getAllGenres();

    GenreDTO createGenre(GenreDTO dto);


    GenreDTO updateGenre(Long id, GenreDTO dto);


    void deleteGenre(Long id);
}
