package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.movieService;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.eq;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockMultipartFile;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.PosterDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.movie.NotFoundExceptionPoster;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.movie.NotFoundMovieException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.movie.MovieMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.movie.MovieMapperImpl;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie.Movie;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie.Poster;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.movieRepository.MovieRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.movieRepository.PosterRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.storage.FileStorageService;

/**
 * Pruebas unitarias para PosterServiceImplements.
 */
@ExtendWith(MockitoExtension.class)
class PosterServiceImplementsTest {

    @InjectMocks
    private PosterServiceImplements service;

    @Mock
    private PosterRepository posterRepository;

    @Mock
    private MovieRepository movieRepository;

    @Mock
    private FileStorageService fileStorageService;

    @Spy
    private MovieMapper movieMapper = new MovieMapperImpl();

    @Test
    void testAddPosterToMovie() {
        // Given
        MockMultipartFile file = new MockMultipartFile("file", "test.jpg", "image/jpeg", "test data".getBytes());
        Movie movieEntity = new Movie();
        Poster posterEntity = new Poster();
        posterEntity.setImageUrl("https://azure.url/image.jpg");

        when(movieRepository.findById(anyLong())).thenReturn(Optional.of(movieEntity));
        when(fileStorageService.uploadPosterImage(eq(file), anyLong(), any()))
                .thenReturn("https://azure.url/image.jpg");
        when(posterRepository.save(any(Poster.class))).thenReturn(posterEntity);

        // When
        PosterDTO result = service.addPosterToMovie(1L, file);

        // Then
        assertNotNull(result);
        assertEquals("https://azure.url/image.jpg", result.imageUrl());
        verify(fileStorageService).uploadPosterImage(any(), anyLong(), any());
    }

    @Test
    void testGetPostersByMovieId() {
        // Given
        Movie movieEntity = new Movie();
        Poster posterEntity = new Poster();
        posterEntity.setId(1L);
        posterEntity.setImageUrl("https://azure.url/image.jpg");
        when(movieRepository.existsById(anyLong())).thenReturn(true);
        when(posterRepository.findByMovieId(anyLong())).thenReturn(List.of(posterEntity));

        // When
        List<PosterDTO> result = service.getPostersByMovieId(1L);

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("https://azure.url/image.jpg", result.get(0).imageUrl());
    }

    @Test
    void testDeletePoster() {
        // Given
        Poster posterEntity = new Poster();
        when(posterRepository.findById(anyLong())).thenReturn(Optional.of(posterEntity));

        // When
        service.deletePoster(1L);

        // Then
        verify(posterRepository).delete(any(Poster.class));
    }

    @Test
    void testAddPosterToMovieThrowsNotFoundMovieException() {
        // Given
        MockMultipartFile file = new MockMultipartFile("file", "test.jpg", "image/jpeg", "test data".getBytes());
        when(movieRepository.findById(anyLong())).thenReturn(Optional.empty());

        // When & Then
        assertThrows(NotFoundMovieException.class, () -> service.addPosterToMovie(1L, file));
    }

    @Test
    void testDeletePosterThrowsNotFoundExceptionPoster() {
        // Given
        when(posterRepository.findById(anyLong())).thenReturn(Optional.empty());

        // When & Then
        assertThrows(NotFoundExceptionPoster.class, () -> service.deletePoster(1L));
    }

    @Test
    void testGetPostersByMovieIdThrowsNotFoundMovieException() {
        // Given
        when(movieRepository.existsById(anyLong())).thenReturn(false);

        // When & Then
        assertThrows(NotFoundMovieException.class, () -> service.getPostersByMovieId(1L));
    }
}