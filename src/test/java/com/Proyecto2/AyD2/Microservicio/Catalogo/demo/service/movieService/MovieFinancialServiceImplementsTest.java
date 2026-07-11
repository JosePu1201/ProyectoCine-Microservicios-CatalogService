package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.movieService;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieFinancialDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.movie.MovieMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.movie.MovieMapperImpl;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie.MovieFinancial;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.movieRepository.MovieFinancialRepository;

/**
 * Pruebas unitarias para MovieFinancialServiceImplements.
 */
@ExtendWith(MockitoExtension.class)
class MovieFinancialServiceImplementsTest {

    @InjectMocks
    private MovieFinancialServiceImplements service;

    @Mock
    private MovieFinancialRepository repository;

    @Spy
    private MovieMapper movieMapper = new MovieMapperImpl();

    @Test
    void testGetFinancialsByMovieId() {
        // Given
        MovieFinancial financialEntity = new MovieFinancial();
        financialEntity.setMovieId(1L);
        financialEntity.setBudget(BigDecimal.valueOf(1000000));
        financialEntity.setRevenue(BigDecimal.valueOf(5000000));
        when(repository.findById(anyLong())).thenReturn(Optional.of(financialEntity));

        MovieFinancialDTO expectedDto = new MovieFinancialDTO(1L, BigDecimal.valueOf(1000000),
                BigDecimal.valueOf(5000000));
        when(movieMapper.toMovieFinancialDTO(financialEntity)).thenReturn(expectedDto);

        // When
        MovieFinancialDTO result = service.getFinancialsByMovieId(1L);

        // Then
        assertNotNull(result);
        assertEquals(1L, result.id());
        assertEquals(BigDecimal.valueOf(1000000), result.budget());
        assertEquals(BigDecimal.valueOf(5000000), result.revenue());
        verify(repository).findById(anyLong());
    }

    @Test
    void testUpdateFinancials() {
        // Given
        MovieFinancial financialEntity = new MovieFinancial();
        financialEntity.setMovieId(1L);
        financialEntity.setBudget(BigDecimal.valueOf(1000000));
        financialEntity.setRevenue(BigDecimal.valueOf(5000000));

        MovieFinancial updatedFinancialEntity = new MovieFinancial();
        updatedFinancialEntity.setMovieId(1L);
        updatedFinancialEntity.setBudget(BigDecimal.valueOf(2000000));
        updatedFinancialEntity.setRevenue(BigDecimal.valueOf(6000000));

        MovieFinancialDTO dto = new MovieFinancialDTO(1L, BigDecimal.valueOf(2000000), BigDecimal.valueOf(6000000));

        when(repository.findById(anyLong())).thenReturn(Optional.of(financialEntity));
        when(repository.save(any(MovieFinancial.class))).thenReturn(updatedFinancialEntity);
        when(movieMapper.toMovieFinancialDTO(updatedFinancialEntity)).thenReturn(dto);

        // When
        MovieFinancialDTO result = service.updateFinancials(1L, dto);

        // Then
        assertNotNull(result);
        assertEquals(1L, result.id());
        assertEquals(BigDecimal.valueOf(2000000), result.budget());
        assertEquals(BigDecimal.valueOf(6000000), result.revenue());
        verify(repository).findById(anyLong());
        verify(repository).save(any(MovieFinancial.class));
    }

    @Test
    void testGetFinancialsByMovieIdThrowsException() {
        // Given
        when(repository.findById(anyLong())).thenReturn(Optional.empty());

        // When & Then
        assertThrows(RuntimeException.class, () -> service.getFinancialsByMovieId(1L));
    }

    @Test
    void testUpdateFinancialsThrowsException() {
        // Given
        MovieFinancialDTO dto = new MovieFinancialDTO(1L, BigDecimal.valueOf(2000000), BigDecimal.valueOf(6000000));
        when(repository.findById(anyLong())).thenReturn(Optional.empty());

        // When & Then
        assertThrows(RuntimeException.class, () -> service.updateFinancials(1L, dto));
    }
}