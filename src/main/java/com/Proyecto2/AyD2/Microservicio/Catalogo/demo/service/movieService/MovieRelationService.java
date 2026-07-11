package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.movieService;

import java.util.List;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieRelationDTO;

/**
 * Interfaz para el servicio de gestión de relaciones entre películas.
 */
public interface MovieRelationService {

    MovieRelationDTO addRelation(MovieRelationDTO dto);

    void removeRelation(Long id);

    List<MovieRelationDTO> getRelationsByMovieId(Long movieId);
}
