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

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.MovieGenreDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.DuplicateMovieGenreException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.NotFoundGenreException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.movie.NotFoundMovieException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.catalog.CatalogMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Genre;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.MovieGenre;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie.Movie;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.GenreRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.MovieGenreRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.movieRepository.MovieRepository;

@ExtendWith(MockitoExtension.class)
class MovieGenreServiceImplementsTest {

    @InjectMocks
    private MovieGenreServiceImplements service;
    @Mock
    private MovieGenreRepository movieGenreRepository;
    @Mock
    private MovieRepository movieRepository;
    @Mock
    private GenreRepository genreRepository;
    @Mock
    private CatalogMapper catalogMapper;

    @Test
    void testAddGenreToMovieSuccess() {
        MovieGenreDTO dto = new MovieGenreDTO(null, 1L, 2L);
        Movie movie = new Movie(); movie.setId(1L);
        Genre genre = new Genre(); genre.setId(2L);
        when(movieRepository.findById(1L)).thenReturn(Optional.of(movie));
        when(genreRepository.findById(2L)).thenReturn(Optional.of(genre));
        when(movieGenreRepository.existsByMovieIdAndGenreId(1L, 2L)).thenReturn(false);
        
        MovieGenre entity = new MovieGenre(null, movie, genre);
        MovieGenre saved = new MovieGenre(10L, movie, genre);
        MovieGenreDTO savedDto = new MovieGenreDTO(10L, 1L, 2L);
        
        when(catalogMapper.toMovieGenre(dto)).thenReturn(entity);
        when(movieGenreRepository.save(entity)).thenReturn(saved);
        when(catalogMapper.toMovieGenreDTO(saved)).thenReturn(savedDto);
        
        MovieGenreDTO result = service.addGenreToMovie(dto);
        assertNotNull(result);
        assertEquals(10L, result.id());
        assertEquals(1L, result.movieId());
        assertEquals(2L, result.genreId());
        verify(movieRepository).findById(1L);
        verify(genreRepository).findById(2L);
        verify(movieGenreRepository).existsByMovieIdAndGenreId(1L, 2L);
        verify(catalogMapper).toMovieGenre(dto);
        verify(movieGenreRepository).save(entity);
        verify(catalogMapper).toMovieGenreDTO(saved);
    }

    @Test
    void testAddGenreToMovieFailsIfMovieNotFound() {
        MovieGenreDTO dto = new MovieGenreDTO(null, 99L, 2L);
        when(movieRepository.findById(99L)).thenReturn(Optional.empty());
        NotFoundMovieException ex = assertThrows(NotFoundMovieException.class, () -> service.addGenreToMovie(dto));
        assertEquals("Movie not found", ex.getMessage());
        verify(movieRepository).findById(99L);
        verify(genreRepository, never()).findById(any());
        verify(movieGenreRepository, never()).existsByMovieIdAndGenreId(any(), any());
        verify(movieGenreRepository, never()).save(any());
    }

    @Test
    void testAddGenreToMovieFailsIfGenreNotFound() {
        MovieGenreDTO dto = new MovieGenreDTO(null, 1L, 99L);
        Movie movie = new Movie(); movie.setId(1L);
        when(movieRepository.findById(1L)).thenReturn(Optional.of(movie));
        when(genreRepository.findById(99L)).thenReturn(Optional.empty());
        NotFoundGenreException ex = assertThrows(NotFoundGenreException.class, () -> service.addGenreToMovie(dto));
        assertEquals("Genre not found", ex.getMessage());
        verify(movieRepository).findById(1L);
        verify(genreRepository).findById(99L);
        verify(movieGenreRepository, never()).existsByMovieIdAndGenreId(any(), any());
        verify(movieGenreRepository, never()).save(any());
    }

    @Test
    void testAddGenreToMovieFailsIfRelationExists() {
        MovieGenreDTO dto = new MovieGenreDTO(null, 1L, 2L);
        Movie movie = new Movie(); movie.setId(1L);
        Genre genre = new Genre(); genre.setId(2L);
        when(movieRepository.findById(1L)).thenReturn(Optional.of(movie));
        when(genreRepository.findById(2L)).thenReturn(Optional.of(genre));
        when(movieGenreRepository.existsByMovieIdAndGenreId(1L, 2L)).thenReturn(true);
        DuplicateMovieGenreException ex = assertThrows(DuplicateMovieGenreException.class, () -> service.addGenreToMovie(dto));
        assertEquals("MovieGenre relation already exists", ex.getMessage());
        verify(movieRepository).findById(1L);
        verify(genreRepository).findById(2L);
        verify(movieGenreRepository).existsByMovieIdAndGenreId(1L, 2L);
        verify(movieGenreRepository, never()).save(any());
    }

    @Test
    void testRemoveGenreFromMovieSuccess() {
        Movie movie = new Movie(); movie.setId(1L);
        Genre genre = new Genre(); genre.setId(2L);
        MovieGenre relation = new MovieGenre(10L, movie, genre);
        when(movieGenreRepository.findById(10L)).thenReturn(Optional.of(relation));
        doNothing().when(movieGenreRepository).delete(relation);
        service.removeGenreFromMovie(10L);
        verify(movieGenreRepository).findById(10L);
        verify(movieGenreRepository).delete(relation);
    }

    @Test
    void testRemoveGenreFromMovieNotFound() {
        when(movieGenreRepository.findById(99L)).thenReturn(Optional.empty());
        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.removeGenreFromMovie(99L));
        assertEquals("MovieGenre not found", ex.getMessage());
        verify(movieGenreRepository).findById(99L);
        verify(movieGenreRepository, never()).delete(any());
    }

    @Test
    void testGetGenresByMovieId() {
        Movie movie = new Movie(); movie.setId(1L);
        Genre genre2 = new Genre(); genre2.setId(2L);
        Genre genre3 = new Genre(); genre3.setId(3L);
        
        MovieGenre rel1 = new MovieGenre(10L, movie, genre2);
        MovieGenre rel2 = new MovieGenre(20L, movie, genre3);
        
        List<MovieGenre> relations = Arrays.asList(rel1, rel2);
        
        when(movieGenreRepository.findAll()).thenReturn(relations);
        when(catalogMapper.toMovieGenreDTO(rel1)).thenReturn(new MovieGenreDTO(10L, 1L, 2L));
        when(catalogMapper.toMovieGenreDTO(rel2)).thenReturn(new MovieGenreDTO(20L, 1L, 3L));
        
        List<MovieGenreDTO> result = service.getGenresByMovieId(1L);
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(2L, result.get(0).genreId());
        assertEquals(3L, result.get(1).genreId());
        verify(movieGenreRepository).findAll();
        verify(catalogMapper).toMovieGenreDTO(rel1);
        verify(catalogMapper).toMovieGenreDTO(rel2);
    }
}
