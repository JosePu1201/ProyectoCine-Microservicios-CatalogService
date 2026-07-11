package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.movieService;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieFinancialDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieResponseDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.event.movie.MovieUpdateEvent;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.movie.NotFoundMovieException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.movie.MovieMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.movie.MovieMapperImpl;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie.Movie;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie.MovieFinancial;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.movieRepository.MovieFinancialRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.movieRepository.MovieRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.catalog.CatalogMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.production.ProductionMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Status;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.StatusRepository;
import com.Proyecto2.AyD2.Microservicio.events.NewMovieEvent;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.NotFoundStatusException;
import org.springframework.test.util.ReflectionTestUtils;
import java.math.BigDecimal;

import org.springframework.amqp.rabbit.core.RabbitTemplate;

@ExtendWith(MockitoExtension.class)
class MovieServiceImplementsTest {
    @InjectMocks
    private MovieServiceImplements service;
    @Mock
    private MovieRepository movieRepository;
    @Mock
    private MovieFinancialRepository financialRepository;
    @Mock
    private StatusRepository statusRepository;
    @Mock
    private RabbitTemplate rabbitTemplate;
    @Mock
    private CatalogMapper catalogMapper;
    @Mock
    private ProductionMapper productionMapper;
    @Spy
    private MovieMapper movieMapper = new MovieMapperImpl();

    private Movie movieEntity;
    private MovieFinancial financialEntity;
    private MovieResponseDTO movieDto;
    private MovieFinancialDTO financialDto;
    private final BigDecimal REVENU_VALUE = new BigDecimal(500000.0);
    private final BigDecimal BUDGET_VALUE = new BigDecimal(100000.0);

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(movieMapper, "catalogMapper", catalogMapper);
        ReflectionTestUtils.setField(movieMapper, "productionMapper", productionMapper);

        // Inicialización de entidades y DTOs para pruebas
        movieEntity = new Movie();
        movieEntity.setId(1L);
        movieEntity.setTitle("Test Movie");
        // ...otros campos...

        financialEntity = new MovieFinancial();
        financialEntity.setMovieId(1L);
        // ...otros campos...

        movieDto = new MovieResponseDTO(1L, "Test Movie", null, null, null, null, null, null, null);
        financialDto = new MovieFinancialDTO(1L, BUDGET_VALUE, REVENU_VALUE);

    }

    @Test
    void testCreateMovie() {
        // Solo mockear Repositorios
        when(movieRepository.save(any(Movie.class))).thenReturn(movieEntity);
        when(financialRepository.save(any(MovieFinancial.class))).thenReturn(financialEntity);

        MovieResponseDTO result = service.createMovie(movieDto, financialDto);

        assertNotNull(result);
        assertEquals(1L, result.id());
        verify(movieRepository).save(any(Movie.class));
        verify(financialRepository).save(any(MovieFinancial.class));
    }

    @Test
    void testGetMovieByIdFound() {
        when(movieRepository.findById(1L)).thenReturn(Optional.of(movieEntity));
        when(financialRepository.findByMovieId(1L)).thenReturn(Optional.of(financialEntity));

        MovieResponseDTO result = service.getMovieById(1L);

        assertNotNull(result);
        assertEquals(1L, result.id());
        verify(movieRepository).findById(1L);
        verify(financialRepository).findByMovieId(1L);
    }

    @Test
    void testGetMovieByIdNotFound() {
        when(movieRepository.findById(1L)).thenReturn(Optional.empty());
        // No se debe llamar a financialRepository

        assertThrows(NotFoundMovieException.class, () -> service.getMovieById(1L));
        verify(movieRepository).findById(1L);
        verify(financialRepository, never()).findByMovieId(anyLong());
    }

    @Test
    void testGetAllMovies() {
        when(movieRepository.findAll()).thenReturn(Arrays.asList(movieEntity));
        when(financialRepository.findByMovieId(1L)).thenReturn(Optional.of(financialEntity));

        List<MovieResponseDTO> result = service.getAllMovies();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(1L, result.get(0).id());
        verify(movieRepository).findAll();
        verify(financialRepository).findByMovieId(1L);
    }

    @Test
    void testDeleteMovieFound() {
        Status statusEntity = new Status(5L, "Inactivo");
        when(statusRepository.findById(5L)).thenReturn(Optional.of(statusEntity));
        when(movieRepository.findById(1L)).thenReturn(Optional.of(movieEntity));
        when(movieRepository.save(any(Movie.class))).thenReturn(movieEntity);

        service.deleteMovie(1L);

        verify(statusRepository).findById(5L);
        verify(movieRepository).findById(1L);
        verify(movieRepository).save(any(Movie.class));
    }

    @Test
    void testDeleteMovieNotFound() {
        Status statusEntity = new Status(5L, "Inactivo");
        when(statusRepository.findById(5L)).thenReturn(Optional.of(statusEntity));
        when(movieRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(NotFoundMovieException.class, () -> service.deleteMovie(1L));
        verify(statusRepository).findById(5L);
        verify(movieRepository).findById(1L);
        verify(movieRepository, never()).save(any(Movie.class));
    }

    @Test
    void testUpdateMovieFound() {
        when(movieRepository.findById(1L)).thenReturn(Optional.of(movieEntity));
        when(movieRepository.save(any(Movie.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(financialRepository.findByMovieId(1L)).thenReturn(Optional.of(financialEntity));

        MovieResponseDTO updatedDto = new MovieResponseDTO(1L, "Updated Title", "Nueva sinopsis", 120, 2025, null, null,
                null, null);

        MovieResponseDTO result = service.updateMovie(1L, updatedDto);

        assertNotNull(result);
        assertEquals("Updated Title", result.title());
        assertEquals(120, result.durationMinutes());
        verify(movieRepository).findById(1L);
        verify(movieRepository).save(any(Movie.class));
        verify(rabbitTemplate).convertAndSend(
                eq("movie.exchange"),
                eq("movie.updated"),
                any(NewMovieEvent.class)
        );
    }

    @Test
    void testUpdateMovieNotFound() {
        when(movieRepository.findById(1L)).thenReturn(Optional.empty());
        MovieResponseDTO updatedDto = new MovieResponseDTO(1L, "Updated Title", "Nueva sinopsis", 120, 2025, null, null,
                null, null);
        assertThrows(NotFoundMovieException.class, () -> service.updateMovie(1L, updatedDto));
        verify(movieRepository).findById(1L);
        verify(movieRepository, never()).save(any(Movie.class));
    }

    @Test
    void testCreateMovie_DuplicateTitle_ThrowsIllegalArgumentException() {
        when(movieRepository.findByTitle(movieDto.title())).thenReturn(movieEntity);
        assertThrows(IllegalArgumentException.class, () -> service.createMovie(movieDto, financialDto));
    }

    @Test
    void testCreateMovie_NullFinancials_Success() {
        when(movieRepository.findByTitle(movieDto.title())).thenReturn(null);
        when(movieRepository.save(any(Movie.class))).thenReturn(movieEntity);

        MovieResponseDTO result = service.createMovie(movieDto, null);

        assertNotNull(result);
        verify(movieRepository).save(any(Movie.class));
        verify(financialRepository, never()).save(any());
    }

    @Test
    void testGetMovieByIdFound_NullFinancials_Success() {
        when(movieRepository.findById(1L)).thenReturn(Optional.of(movieEntity));
        when(financialRepository.findByMovieId(1L)).thenReturn(Optional.empty());

        MovieResponseDTO result = service.getMovieById(1L);

        assertNotNull(result);
        assertEquals(1L, result.id());
        verify(movieRepository).findById(1L);
        verify(financialRepository).findByMovieId(1L);
    }

    @Test
    void testDeleteMovie_StatusNotFound_ThrowsNotFoundStatusException() {
        when(statusRepository.findById(5L)).thenReturn(Optional.empty());
        assertThrows(NotFoundStatusException.class, () -> service.deleteMovie(1L));
    }

    @Test
    void testUpdateMovie_NullDto_ThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> service.updateMovie(1L, null));
    }

    @Test
    void testUpdateMovie_TitleNotChanged_NoEventSent() {
        movieEntity.setTitle("Test Movie");
        when(movieRepository.findById(1L)).thenReturn(Optional.of(movieEntity));
        when(movieRepository.save(any(Movie.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(financialRepository.findByMovieId(1L)).thenReturn(Optional.of(financialEntity));

        MovieResponseDTO updatedDto = new MovieResponseDTO(1L, "Test Movie", "Nueva sinopsis", 120, 2025, null, null,
                null, null);

        MovieResponseDTO result = service.updateMovie(1L, updatedDto);

        assertNotNull(result);
        assertEquals("Test Movie", result.title());
        verify(movieRepository).findById(1L);
        verify(movieRepository).save(any(Movie.class));
        verify(rabbitTemplate, never()).convertAndSend(anyString(), anyString(), any(NewMovieEvent.class));
    }
}
