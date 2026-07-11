package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.GenreDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.DuplicateGenreException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.NotFoundGenreException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.catalog.CatalogMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Genre;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.GenreRepository;

/**
 * Pruebas unitarias para GenreServiceImplements
 */
@ExtendWith(MockitoExtension.class)
class GenreServiceImplementsTest {

    @Mock
    private GenreRepository repository;

    @Spy
    private CatalogMapper catalogMapper;

    @InjectMocks
    private GenreServiceImplements service;

    private Genre genre;
    private GenreDTO genreDTO;

    @BeforeEach
    void setUp() {
        genre = new Genre(1L, "Action");
        genreDTO = new GenreDTO(1L, "Action");
    }

    @Test
    void shouldReturnGenreDTOWhenGenreExists() {
        // Given
        when(repository.findById(1L)).thenReturn(Optional.of(genre));
        when(catalogMapper.toGenreDTO(genre)).thenReturn(genreDTO);
        // When
        GenreDTO result = service.getGenreById(1L);
        // Then
        assertThat(result).isEqualTo(genreDTO);
        verify(repository).findById(1L);
        verify(catalogMapper).toGenreDTO(genre);
    }

    @Test
    void shouldThrowNotFoundGenreExceptionWhenGenreDoesNotExist() {
        // Given
        when(repository.findById(2L)).thenReturn(Optional.empty());
        // When/Then
        assertThatThrownBy(() -> service.getGenreById(2L))
                .isInstanceOf(NotFoundGenreException.class)
                .hasMessageContaining("Genre not found");
        verify(repository).findById(2L);
    }

    @Test
    void shouldReturnListOfGenreDTOs() {
        // Given
        List<Genre> genres = Arrays.asList(
                new Genre(1L, "Action"),
                new Genre(2L, "Comedy")
        );
        when(repository.findAll()).thenReturn(genres);
        when(catalogMapper.toGenreDTO(genres.get(0))).thenReturn(new GenreDTO(1L, "Action"));
        when(catalogMapper.toGenreDTO(genres.get(1))).thenReturn(new GenreDTO(2L, "Comedy"));
        // When
        List<GenreDTO> result = service.getAllGenres();
        // Then
        assertThat(result).hasSize(2)
                .extracting(GenreDTO::name)
                .containsExactly("Action", "Comedy");
        verify(repository).findAll();
        verify(catalogMapper).toGenreDTO(genres.get(0));
        verify(catalogMapper).toGenreDTO(genres.get(1));
    }

    @Test
    void shouldReturnEmptyListWhenNoGenresExist() {
        // Given
        when(repository.findAll()).thenReturn(Collections.emptyList());
        // When
        List<GenreDTO> result = service.getAllGenres();
        // Then
        assertThat(result).isEmpty();
        verify(repository).findAll();
    }

    @Test
    void shouldCreateAndReturnGenreDTOWhenNameIsUnique() {
        // Given
        GenreDTO newDTO = new GenreDTO(null, "Drama");
        Genre newGenre = new Genre(null, "Drama");
        Genre savedGenre = new Genre(3L, "Drama");
        when(repository.existsByNameIgnoreCase("Drama")).thenReturn(false);
        when(catalogMapper.toGenre(newDTO)).thenReturn(newGenre);
        when(repository.save(newGenre)).thenReturn(savedGenre);
        when(catalogMapper.toGenreDTO(savedGenre)).thenReturn(new GenreDTO(3L, "Drama"));
        // When
        GenreDTO result = service.createGenre(newDTO);
        // Then
        assertThat(result).isEqualTo(new GenreDTO(3L, "Drama"));
        verify(repository).existsByNameIgnoreCase("Drama");
        verify(catalogMapper).toGenre(newDTO);
        verify(repository).save(newGenre);
        verify(catalogMapper).toGenreDTO(savedGenre);
    }

    @Test
    void shouldThrowDuplicateGenreExceptionWhenNameExists() {
        // Given
        GenreDTO newDTO = new GenreDTO(null, "Action");
        when(repository.existsByNameIgnoreCase("Action")).thenReturn(true);
        // When/Then
        assertThatThrownBy(() -> service.createGenre(newDTO))
                .isInstanceOf(DuplicateGenreException.class)
                .hasMessageContaining("Genre name already exists");
        verify(repository).existsByNameIgnoreCase("Action");
        verify(repository, never()).save(any(Genre.class));
    }

    @Test
    void shouldUpdateAndReturnGenreDTOWhenGenreExistsAndNameIsUnique() {
        // Given
        GenreDTO updateDTO = new GenreDTO(null, "Thriller");
        Genre existing = new Genre(1L, "Action");
        Genre updated = new Genre(1L, "Thriller");
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.existsByNameIgnoreCase("Thriller")).thenReturn(false);
        when(repository.save(any(Genre.class))).thenReturn(updated);
        when(catalogMapper.toGenreDTO(updated)).thenReturn(new GenreDTO(1L, "Thriller"));
        // When
        GenreDTO result = service.updateGenre(1L, updateDTO);
        // Then
        assertEquals(new GenreDTO(1L, "Thriller"), result);
        verify(repository).findById(1L);
        verify(repository).existsByNameIgnoreCase("Thriller");
        verify(repository).save(any(Genre.class));
        verify(catalogMapper).toGenreDTO(updated);
    }

    @Test
    void shouldThrowNotFoundGenreExceptionWhenGenreDoesNotExistTree() {
        // Given
        GenreDTO updateDTO = new GenreDTO(null, "Thriller");
        when(repository.findById(2L)).thenReturn(Optional.empty());
        // When/Then
        assertThatThrownBy(() -> service.updateGenre(2L, updateDTO))
                .isInstanceOf(NotFoundGenreException.class)
                .hasMessageContaining("Genre not found");
        verify(repository).findById(2L);
        verify(repository, never()).save(any(Genre.class));
    }

    @Test
    void shouldThrowDuplicateGenreExceptionWhenNameExistsOnUpdate() {
        // Given
        GenreDTO updateDTO = new GenreDTO(null, "Comedy");
        Genre existing = new Genre(1L, "Action");
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.existsByNameIgnoreCase("Comedy")).thenReturn(true);
        // When/Then
        assertThatThrownBy(() -> service.updateGenre(1L, updateDTO))
                .isInstanceOf(DuplicateGenreException.class)
                .hasMessageContaining("Genre name already exists");
        verify(repository).findById(1L);
        verify(repository).existsByNameIgnoreCase("Comedy");
        verify(repository, never()).save(any(Genre.class));
    }

    @Test
    void shouldDeleteGenreWhenExists() {
        // Given
        when(repository.existsById(1L)).thenReturn(true);
        doNothing().when(repository).deleteById(1L);
        // When
        service.deleteGenre(1L);
        // Then
        verify(repository).existsById(1L);
        verify(repository).deleteById(1L);
    }

    @Test
    void shouldThrowNotFoundGenreExceptionWhenGenreDoesNotExistTwo() {
        // Given
        when(repository.existsById(2L)).thenReturn(false);
        // When/Then
        assertThatThrownBy(() -> service.deleteGenre(2L))
                .isInstanceOf(NotFoundGenreException.class)
                .hasMessageContaining("Genre not found");
        verify(repository).existsById(2L);
        verify(repository, never()).deleteById(anyLong());
    }
}
