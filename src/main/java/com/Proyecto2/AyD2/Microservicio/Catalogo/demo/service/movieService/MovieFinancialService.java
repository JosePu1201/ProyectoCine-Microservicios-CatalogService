package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.movieService;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieFinancialDTO;


/**
 * Interfaz para el servicio de gestión de datos financieros de películas.
 */
public interface MovieFinancialService {


    MovieFinancialDTO getFinancialsByMovieId(Long movieId);

 
    MovieFinancialDTO updateFinancials(Long movieId, MovieFinancialDTO dto);
}