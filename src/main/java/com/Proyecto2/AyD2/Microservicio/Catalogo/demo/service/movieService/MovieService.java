package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.movieService;

import java.util.List;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieFinancialDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieFullResponseDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieResponseDTO;

public interface MovieService {

    MovieResponseDTO getMovieById(Long id);

    List<MovieResponseDTO> getAllMovies();

    List<MovieFullResponseDTO> getAllMoviesFull();

    MovieFullResponseDTO getMovieByIdFull(Long id);

    MovieResponseDTO createMovie(MovieResponseDTO movieDto, MovieFinancialDTO financialDto);

    void deleteMovie(Long id);

    MovieResponseDTO updateMovie(Long id, MovieResponseDTO movieDto);
}
