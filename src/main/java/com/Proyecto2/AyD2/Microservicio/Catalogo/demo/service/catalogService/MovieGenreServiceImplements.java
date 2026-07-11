package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.MovieGenreDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.DuplicateMovieGenreException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.NotFoundGenreException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.movie.NotFoundMovieException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.catalog.CatalogMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.MovieGenre;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.GenreRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.MovieGenreRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.movieRepository.MovieRepository;

import lombok.RequiredArgsConstructor;

/**
 * Implementación de MovieGenreService para la gestión de relaciones película-género.
 */
@Service
@RequiredArgsConstructor
public class MovieGenreServiceImplements implements MovieGenreService {
    private final MovieGenreRepository movieGenreRepository;
    private final MovieRepository movieRepository;
    private final GenreRepository genreRepository;
    private final CatalogMapper catalogMapper;

    @Override
    @Transactional
    public MovieGenreDTO addGenreToMovie(MovieGenreDTO dto) {
        // Validar existencia de película
        if (movieRepository.findById(dto.movieId()).isEmpty()) {
            throw new NotFoundMovieException("Movie not found");
        }
        // Validar existencia de género
        if (genreRepository.findById(dto.genreId()).isEmpty()) {
            throw new NotFoundGenreException("Genre not found");
        }
        // Validar duplicidad
        if (movieGenreRepository.existsByMovieIdAndGenreId(dto.movieId(), dto.genreId())) {
            throw new DuplicateMovieGenreException("MovieGenre relation already exists");
        }
        MovieGenre entity = catalogMapper.toMovieGenre(dto);
        MovieGenre saved = movieGenreRepository.save(entity);
        return catalogMapper.toMovieGenreDTO(saved);
    }

    @Override
    @Transactional
    public void removeGenreFromMovie(Long id) {
        MovieGenre relation = movieGenreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("MovieGenre not found"));
        movieGenreRepository.delete(relation);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovieGenreDTO> getGenresByMovieId(Long movieId) {
        return movieGenreRepository.findAll().stream()
                .filter(rel -> rel.getMovie().getId().equals(movieId))
                .map(catalogMapper::toMovieGenreDTO)
                .collect(Collectors.toList());
    }
}
