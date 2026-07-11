package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.movieService;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieRelationDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.NotFoundRelationType;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.movie.DuplicateRelationException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.movie.NotFoundMovieException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.movie.NotFoundRelationException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.movie.MovieMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.movie.MovieMapperImpl;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.RelationType;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie.Movie;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie.MovieRelation;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.RelationTypeRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.movieRepository.MovieRelationRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.movieRepository.MovieRepository;

/**
 * Pruebas unitarias para la implementación de MovieRelationService.
 */
@ExtendWith(MockitoExtension.class)
class MovieRelationServiceImplementsTest {

    @InjectMocks
    private MovieRelationServiceImplements service;

    @Mock
    private MovieRelationRepository relationRepository;

    @Mock
    private MovieRepository movieRepository;

    @Mock
    private RelationTypeRepository relationTypeRepository;

    @Spy
    private MovieMapper movieMapper = new MovieMapperImpl();

    private Movie movie;
    private Movie relatedMovie;
    private RelationType relationType;
    private MovieRelation relation;
    private MovieRelationDTO dto;

    private static final Long MOVIE_ID = 1L;
    private static final Long RELATED_MOVIE_ID = 2L;
    private static final Long RELATION_TYPE_ID = 3L;
    private static final Long RELATION_ID = 4L;

    @BeforeEach
    void setUp() {
        movie = new Movie();
        movie.setId(MOVIE_ID);

        relatedMovie = new Movie();
        relatedMovie.setId(RELATED_MOVIE_ID);

        relationType = new RelationType();
        relationType.setId(RELATION_TYPE_ID);

        relation = new MovieRelation();
        relation.setId(RELATION_ID);
        relation.setMovie(movie);
        relation.setRelatedMovie(relatedMovie);
        relation.setRelationType(relationType);

        dto = new MovieRelationDTO(null, MOVIE_ID, RELATED_MOVIE_ID, RELATION_TYPE_ID);
    }

    @Test
    void testAddRelation_Success() {
        // Given
        when(movieRepository.findById(MOVIE_ID)).thenReturn(Optional.of(movie));
        when(movieRepository.findById(RELATED_MOVIE_ID)).thenReturn(Optional.of(relatedMovie));
        when(relationTypeRepository.findById(RELATION_TYPE_ID)).thenReturn(Optional.of(relationType));
        when(relationRepository.existsByMovieIdAndRelatedMovieId(MOVIE_ID, RELATED_MOVIE_ID)).thenReturn(false);
        when(relationRepository.save(any(MovieRelation.class))).thenReturn(relation);

        // When
        MovieRelationDTO result = service.addRelation(dto);

        // Then
        assertNotNull(result);
        assertEquals(RELATION_ID, result.id());
        verify(relationRepository).save(any(MovieRelation.class));
    }

    @Test
    void testAddRelation_MovieNotFound() {
        // Given
        when(movieRepository.findById(MOVIE_ID)).thenReturn(Optional.empty());

        // When & Then
        NotFoundMovieException exception = assertThrows(NotFoundMovieException.class, () -> service.addRelation(dto));
        assertTrue(exception.getMessage().contains("Movie not found"));
        verify(relationRepository, never()).save(any());
    }

    @Test
    void testAddRelation_RelatedMovieNotFound() {
        // Given
        when(movieRepository.findById(MOVIE_ID)).thenReturn(Optional.of(movie));
        when(movieRepository.findById(RELATED_MOVIE_ID)).thenReturn(Optional.empty());

        // When & Then
        NotFoundMovieException exception = assertThrows(NotFoundMovieException.class, () -> service.addRelation(dto));
        assertTrue(exception.getMessage().contains("Related movie not found"));
    }

    @Test
    void testAddRelation_RelationTypeNotFound() {
        // Given
        when(movieRepository.findById(MOVIE_ID)).thenReturn(Optional.of(movie));
        when(movieRepository.findById(RELATED_MOVIE_ID)).thenReturn(Optional.of(relatedMovie));
        when(relationTypeRepository.findById(RELATION_TYPE_ID)).thenReturn(Optional.empty());

        // When & Then
        NotFoundRelationType exception = assertThrows(NotFoundRelationType.class, () -> service.addRelation(dto));
        assertTrue(exception.getMessage().contains("Relation type not found"));
    }

    @Test
    void testAddRelation_DuplicateRelation() {
        // Given
        when(movieRepository.findById(MOVIE_ID)).thenReturn(Optional.of(movie));
        when(movieRepository.findById(RELATED_MOVIE_ID)).thenReturn(Optional.of(relatedMovie));
        when(relationTypeRepository.findById(RELATION_TYPE_ID)).thenReturn(Optional.of(relationType));
        when(relationRepository.existsByMovieIdAndRelatedMovieId(MOVIE_ID, RELATED_MOVIE_ID)).thenReturn(true);

        // When & Then
        DuplicateRelationException exception = assertThrows(DuplicateRelationException.class,
                () -> service.addRelation(dto));
        assertTrue(exception.getMessage().contains("Relation already exists"));
    }

    @Test
    void testRemoveRelation_Success() {
        // Given
        when(relationRepository.existsById(RELATION_ID)).thenReturn(true);

        // When
        service.removeRelation(RELATION_ID);

        // Then
        verify(relationRepository).deleteById(RELATION_ID);
    }

    @Test
    void testRemoveRelation_NotFound() {
        // Given
        when(relationRepository.existsById(RELATION_ID)).thenReturn(false);

        // When & Then
        NotFoundRelationException exception = assertThrows(NotFoundRelationException.class,
                () -> service.removeRelation(RELATION_ID));
        assertTrue(exception.getMessage().contains("Relation not found"));
    }

    @Test
    void testGetRelationsByMovieId_Success() {
        // Given
        when(relationRepository.findByMovieId(MOVIE_ID)).thenReturn(Collections.singletonList(relation));

        // When
        List<MovieRelationDTO> results = service.getRelationsByMovieId(MOVIE_ID);

        // Then
        assertNotNull(results);
        assertEquals(1, results.size());
        assertEquals(RELATION_ID, results.get(0).id());
    }
}
