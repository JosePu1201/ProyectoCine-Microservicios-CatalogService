package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.MovieLanguageDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.DuplicateMoviLanguageException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.NotFoundLanguageException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.movie.NotFoundMovieException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.catalog.CatalogMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.MovieLanguage;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.LanguageRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.MovieLanguageRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.movieRepository.MovieRepository;

import lombok.RequiredArgsConstructor;

/**
 * Implementación de MovieLanguageService para la gestión de relaciones película-lenguaje.
 */
@Service
@RequiredArgsConstructor
public class MovieLanguageServiceImplements implements MovieLanguageService {
    private final MovieLanguageRepository movieLanguageRepository;
    private final MovieRepository movieRepository;
    private final LanguageRepository languageRepository;
    private final CatalogMapper catalogMapper;

    @Override
    @Transactional
    public MovieLanguageDTO addLanguageToMovie(MovieLanguageDTO dto) {
        // Validar existencia de película
        if (movieRepository.findById(dto.movieId()).isEmpty()) {
            throw new NotFoundMovieException("Movie not found");
        }
        // Validar existencia de lenguaje
        if (languageRepository.findById(dto.languageId()).isEmpty()) {
            throw new NotFoundLanguageException("Language not found");
        }
        // Validar duplicidad
        if (movieLanguageRepository.existsByMovieIdAndLanguageId(dto.movieId(), dto.languageId())) {
            throw new DuplicateMoviLanguageException("The language is already assigned to this movie");
        }
        MovieLanguage entity = catalogMapper.toMovieLanguage(dto);
        MovieLanguage saved = movieLanguageRepository.save(entity);
        return catalogMapper.toMovieLanguageDTO(saved);
    }

    @Override
    @Transactional
    public void removeLanguageFromMovie(Long id) {
        MovieLanguage relation = movieLanguageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("MovieLanguage not found"));
        movieLanguageRepository.delete(relation);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovieLanguageDTO> getLanguagesByMovieId(Long movieId) {
        return movieLanguageRepository.findAll().stream()
                .filter(rel -> rel.getMovie().getId().equals(movieId))
                .map(catalogMapper::toMovieLanguageDTO)
                .collect(Collectors.toList());
    }
}
