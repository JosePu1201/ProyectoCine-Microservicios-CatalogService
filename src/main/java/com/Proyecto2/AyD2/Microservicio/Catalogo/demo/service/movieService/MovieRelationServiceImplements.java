package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.movieService;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieRelationDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.NotFoundRelationType;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.movie.DuplicateRelationException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.movie.NotFoundMovieException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.movie.NotFoundRelationException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.movie.MovieMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie.MovieRelation;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.RelationTypeRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.movieRepository.MovieRelationRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.movieRepository.MovieRepository;

import lombok.RequiredArgsConstructor;

/**
 * Implementación del servicio MovieRelationService.
 * Gestiona las conexiones lógicas entre películas.
 */
@Service
@RequiredArgsConstructor
public class MovieRelationServiceImplements implements MovieRelationService {

    private final MovieRelationRepository relationRepository;
    private final MovieRepository movieRepository;
    private final RelationTypeRepository relationTypeRepository;
    private final MovieMapper movieMapper;

    @Override
    @Transactional
    public MovieRelationDTO addRelation(MovieRelationDTO dto) {
        // VALIDACIÓN 1: Verificar que el movieId exista
        if (movieRepository.findById(dto.movieId()).isEmpty()) {
            throw new NotFoundMovieException("Movie not found with ID: " + dto.movieId());
        }

        // VALIDACIÓN 2: Verificar que el relatedMovieId exista
        if (movieRepository.findById(dto.relatedMovieId()).isEmpty()) {
            throw new NotFoundMovieException("Related movie not found with ID: " + dto.relatedMovieId());
        }

        // VALIDACIÓN 3: Verificar que el relationTypeId exista
        if (relationTypeRepository.findById(dto.relationTypeId()).isEmpty()) {
            throw new NotFoundRelationType("Relation type not found with ID: " + dto.relationTypeId());
        }

        // VALIDACIÓN 4: Verificar que la relación exacta no exista previamente
        if (relationRepository.existsByMovieIdAndRelatedMovieId(dto.movieId(), dto.relatedMovieId())) {
            throw new DuplicateRelationException("Relation already exists between these movies");
        }

        MovieRelation relation = movieMapper.toMovieRelation(dto);
        MovieRelation savedRelation = relationRepository.save(relation);
        return movieMapper.toMovieRelationDTO(savedRelation);
    }

    @Override
    @Transactional
    public void removeRelation(Long id) {
        if (!relationRepository.existsById(id)) {
            throw new NotFoundRelationException("Relation not found with ID: " + id);
        }
        relationRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovieRelationDTO> getRelationsByMovieId(Long movieId) {
        return relationRepository.findByMovieId(movieId).stream()
                .map(movieMapper::toMovieRelationDTO)
                .collect(Collectors.toList());
    }
}
