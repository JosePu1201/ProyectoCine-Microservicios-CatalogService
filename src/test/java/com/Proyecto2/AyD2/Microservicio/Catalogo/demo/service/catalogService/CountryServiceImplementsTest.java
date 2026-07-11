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

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.CountryDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.DuplicateCountryException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.NotFoundCountryException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.catalog.CatalogMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Country;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.CountryRepository;

/**
 * Pruebas unitarias para CountryServiceImplements siguiendo TDD y BDD.
 */
@ExtendWith(MockitoExtension.class)
class CountryServiceImplementsTest {

    @Mock
    private CountryRepository repository;

    @Spy
    private CatalogMapper catalogMapper = org.mapstruct.factory.Mappers.getMapper(CatalogMapper.class);

    @InjectMocks
    private CountryServiceImplements service;

    private Country country;
    private CountryDTO countryDTO;

    @BeforeEach
    void setUp() {
        country = new Country(1L, "México");
        countryDTO = new CountryDTO(1L, "México");
    }

    @Test
    void shouldReturnCountryDTOWhenCountryExists() {
        // Given
        when(repository.findById(1L)).thenReturn(Optional.of(country));
        // When
        CountryDTO result = service.getCountryById(1L);
        // Then
        assertThat(result).isEqualTo(countryDTO);
        verify(repository).findById(1L);
    }

    @Test
    void shouldThrowNotFoundCountryExceptionWhenCountryDoesNotExistTwo() {
        // Given
        when(repository.findById(2L)).thenReturn(Optional.empty());
        // When/Then
        assertThatThrownBy(() -> service.getCountryById(2L))
                .isInstanceOf(NotFoundCountryException.class)
                .hasMessageContaining("Country not found");
        verify(repository).findById(2L);
    }

    @Test
    void shouldReturnListOfCountryDTOs() {
        // Given
        List<Country> countries = Arrays.asList(
                new Country(1L, "México"),
                new Country(2L, "Argentina")
        );
        when(repository.findAll()).thenReturn(countries);
        // When
        List<CountryDTO> result = service.getAllCountries();
        // Then
        assertThat(result).hasSize(2)
                .extracting(CountryDTO::name)
                .containsExactly("México", "Argentina");
        verify(repository).findAll();
    }

    @Test
    void shouldReturnEmptyListWhenNoCountriesExist() {
        // Given
        when(repository.findAll()).thenReturn(Collections.emptyList());
        // When
        List<CountryDTO> result = service.getAllCountries();
        // Then
        assertThat(result).isEmpty();
        verify(repository).findAll();
    }

    @Test
    void shouldCreateAndReturnCountryDTOWhenNameIsUnique() {
        // Given
        CountryDTO newDTO = new CountryDTO(null, "Chile");
        Country newCountry = new Country(null, "Chile");
        Country savedCountry = new Country(3L, "Chile");
        when(repository.existsByNameIgnoreCase("Chile")).thenReturn(false);
        when(repository.save(any(Country.class))).thenReturn(savedCountry);
        // When
        CountryDTO result = service.createCountry(newDTO);
        // Then
        assertThat(result).isEqualTo(new CountryDTO(3L, "Chile"));
        verify(repository).existsByNameIgnoreCase("Chile");
        verify(repository).save(any(Country.class));
    }

    @Test
    void shouldThrowDuplicateCountryExceptionWhenNameExists() {
        // Given
        CountryDTO newDTO = new CountryDTO(null, "México");
        when(repository.existsByNameIgnoreCase("México")).thenReturn(true);
        // When/Then
        assertThatThrownBy(() -> service.createCountry(newDTO))
                .isInstanceOf(DuplicateCountryException.class)
                .hasMessageContaining("Country name already exists");
        verify(repository).existsByNameIgnoreCase("México");
        verify(repository, never()).save(any(Country.class));
    }

    @Test
    void shouldUpdateAndReturnCountryDTOWhenCountryExists() {
        // Given
        CountryDTO updateDTO = new CountryDTO(null, "Perú");
        Country existing = new Country(1L, "México");
        Country updated = new Country(1L, "Perú");
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.save(any(Country.class))).thenReturn(updated);
        // When
        CountryDTO result = service.updateCountry(1L, updateDTO);
        // Then
        assertEquals(catalogMapper.toCountryDTO(updated), result);
        verify(repository).save(any(Country.class));
    }

    @Test
    void shouldThrowNotFoundCountryExceptionWhenCountryDoesNotExist() {
        // Given
        CountryDTO updateDTO = new CountryDTO(null, "Perú");
        when(repository.findById(2L)).thenReturn(Optional.empty());
        // When/Then
        assertThatThrownBy(() -> service.updateCountry(2L, updateDTO))
                .isInstanceOf(NotFoundCountryException.class)
                .hasMessageContaining("Country not found");
        verify(repository).findById(2L);
        verify(repository, never()).save(any(Country.class));
    }

    @Test
    void shouldDeleteCountryWhenExists() {
        // Given
        when(repository.existsById(1L)).thenReturn(true);
        doNothing().when(repository).deleteById(1L);
        // When
        service.deleteCountry(1L);
        // Then
        verify(repository).existsById(1L);
        verify(repository).deleteById(1L);
    }

    @Test
    void shouldThrowNotFoundCountryExceptionWhenCountryDoesNotExisttwo() {
        // Given
        when(repository.existsById(2L)).thenReturn(false);
        // When/Then
        assertThatThrownBy(() -> service.deleteCountry(2L))
                .isInstanceOf(NotFoundCountryException.class)
                .hasMessageContaining("Country not found");
        verify(repository).existsById(2L);
        verify(repository, never()).deleteById(anyLong());
    }

}
