package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.movieService;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.PosterDTO;

/**
 * Interfaz para el servicio de gestión de posters.
 */
public interface PosterService {

    List<PosterDTO> getPostersByMovieId(Long movieId);


    PosterDTO addPosterToMovie(Long movieId, MultipartFile file);

 
    void deletePoster(Long id);
}