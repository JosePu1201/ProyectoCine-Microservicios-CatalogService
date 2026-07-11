package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.MovieLanguageDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.DuplicateMoviLanguageException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.NotFoundLanguageException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.movie.NotFoundMovieException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.catalog.CatalogMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Language;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.MovieLanguage;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie.Movie;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.LanguageRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.MovieLanguageRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.movieRepository.MovieRepository;

@ExtendWith(MockitoExtension.class)
class MovieLanguageServiceImplementsTest {

    @InjectMocks
    private MovieLanguageServiceImplements service;
    @Mock
    private MovieLanguageRepository movieLanguageRepository;
    @Mock
    private MovieRepository movieRepository;
    @Mock
    private LanguageRepository languageRepository;
    @Mock
    private CatalogMapper catalogMapper;

    @Test
    void testAddLanguageToMovieSuccess() {
        MovieLanguageDTO dto = new MovieLanguageDTO(null, 1L, 2L);
        Movie movie = new Movie(); movie.setId(1L);
        Language language = new Language(); language.setId(2L);
        when(movieRepository.findById(1L)).thenReturn(Optional.of(movie));
        when(languageRepository.findById(2L)).thenReturn(Optional.of(language));
        when(movieLanguageRepository.existsByMovieIdAndLanguageId(1L, 2L)).thenReturn(false);
        
        MovieLanguage entity = new MovieLanguage(null, movie, language);
        MovieLanguage saved = new MovieLanguage(10L, movie, language);
        MovieLanguageDTO savedDto = new MovieLanguageDTO(10L, 1L, 2L);
        
        when(catalogMapper.toMovieLanguage(dto)).thenReturn(entity);
        when(movieLanguageRepository.save(entity)).thenReturn(saved);
        when(catalogMapper.toMovieLanguageDTO(saved)).thenReturn(savedDto);
        
        MovieLanguageDTO result = service.addLanguageToMovie(dto);
        assertNotNull(result);
        assertEquals(10L, result.id());
        assertEquals(1L, result.movieId());
        assertEquals(2L, result.languageId());
        verify(movieRepository).findById(1L);
        verify(languageRepository).findById(2L);
        verify(movieLanguageRepository).existsByMovieIdAndLanguageId(1L, 2L);
        verify(catalogMapper).toMovieLanguage(dto);
        verify(movieLanguageRepository).save(entity);
        verify(catalogMapper).toMovieLanguageDTO(saved);
    }

    @Test
    void testAddLanguageToMovieFailsIfMovieNotFound() {
        MovieLanguageDTO dto = new MovieLanguageDTO(null, 99L, 2L);
        when(movieRepository.findById(99L)).thenReturn(Optional.empty());
        NotFoundMovieException ex = assertThrows(NotFoundMovieException.class, () -> service.addLanguageToMovie(dto));
        assertEquals("Movie not found", ex.getMessage());
        verify(movieRepository).findById(99L);
        verify(languageRepository, never()).findById(any());
        verify(movieLanguageRepository, never()).existsByMovieIdAndLanguageId(any(), any());
        verify(movieLanguageRepository, never()).save(any());
    }

    @Test
    void testAddLanguageToMovieFailsIfLanguageNotFound() {
        MovieLanguageDTO dto = new MovieLanguageDTO(null, 1L, 99L);
        Movie movie = new Movie(); movie.setId(1L);
        when(movieRepository.findById(1L)).thenReturn(Optional.of(movie));
        when(languageRepository.findById(99L)).thenReturn(Optional.empty());
        NotFoundLanguageException ex = assertThrows(NotFoundLanguageException.class, () -> service.addLanguageToMovie(dto));
        assertEquals("Language not found", ex.getMessage());
        verify(movieRepository).findById(1L);
        verify(languageRepository).findById(99L);
        verify(movieLanguageRepository, never()).existsByMovieIdAndLanguageId(any(), any());
        verify(movieLanguageRepository, never()).save(any());
    }

    @Test
    void testAddLanguageToMovieFailsIfRelationExists() {
        MovieLanguageDTO dto = new MovieLanguageDTO(null, 1L, 2L);
        Movie movie = new Movie(); movie.setId(1L);
        Language language = new Language(); language.setId(2L);
        when(movieRepository.findById(1L)).thenReturn(Optional.of(movie));
        when(languageRepository.findById(2L)).thenReturn(Optional.of(language));
        when(movieLanguageRepository.existsByMovieIdAndLanguageId(1L, 2L)).thenReturn(true);
        DuplicateMoviLanguageException ex = assertThrows(DuplicateMoviLanguageException.class, () -> service.addLanguageToMovie(dto));
        assertEquals("The language is already assigned to this movie", ex.getMessage());
        verify(movieRepository).findById(1L);
        verify(languageRepository).findById(2L);
        verify(movieLanguageRepository).existsByMovieIdAndLanguageId(1L, 2L);
        verify(movieLanguageRepository, never()).save(any());
    }

    @Test
    void testRemoveLanguageFromMovieSuccess() {
        Movie movie = new Movie(); movie.setId(1L);
        Language language = new Language(); language.setId(2L);
        MovieLanguage relation = new MovieLanguage(10L, movie, language);
        when(movieLanguageRepository.findById(10L)).thenReturn(Optional.of(relation));
        doNothing().when(movieLanguageRepository).delete(relation);
        service.removeLanguageFromMovie(10L);
        verify(movieLanguageRepository).findById(10L);
        verify(movieLanguageRepository).delete(relation);
    }

    @Test
    void testRemoveLanguageFromMovieNotFound() {
        when(movieLanguageRepository.findById(99L)).thenReturn(Optional.empty());
        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.removeLanguageFromMovie(99L));
        assertEquals("MovieLanguage not found", ex.getMessage());
        verify(movieLanguageRepository).findById(99L);
        verify(movieLanguageRepository, never()).delete(any());
    }

    @Test
    void testGetLanguagesByMovieId() {
        Movie movie = new Movie(); movie.setId(1L);
        Language lang2 = new Language(); lang2.setId(2L);
        Language lang3 = new Language(); lang3.setId(3L);
        
        MovieLanguage rel1 = new MovieLanguage(1L, movie, lang2);
        MovieLanguage rel2 = new MovieLanguage(2L, movie, lang3);
        
        List<MovieLanguage> relations = Arrays.asList(rel1, rel2);
        
        when(movieLanguageRepository.findAll()).thenReturn(relations);
        when(catalogMapper.toMovieLanguageDTO(rel1)).thenReturn(new MovieLanguageDTO(1L, 1L, 2L));
        when(catalogMapper.toMovieLanguageDTO(rel2)).thenReturn(new MovieLanguageDTO(2L, 1L, 3L));
        
        List<MovieLanguageDTO> result = service.getLanguagesByMovieId(1L);
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(2L, result.get(0).languageId());
        assertEquals(3L, result.get(1).languageId());
        verify(movieLanguageRepository).findAll();
        verify(catalogMapper).toMovieLanguageDTO(rel1);
        verify(catalogMapper).toMovieLanguageDTO(rel2);
    }
}
