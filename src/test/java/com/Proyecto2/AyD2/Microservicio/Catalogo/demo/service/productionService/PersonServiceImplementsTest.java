package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.productionService;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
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

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.production.PersonDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.production.DuplicatePersonException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.production.NotFoundPersonException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.production.ProductionMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.production.ProductionMapperImpl;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Country;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.production.Person;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.CountryRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.productionRepository.PersonRepository;

/**
 * Pruebas unitarias para PersonServiceImplements siguiendo la metodología TDD.
 */
@ExtendWith(MockitoExtension.class)
class PersonServiceImplementsTest {

    @InjectMocks
    private PersonServiceImplements service;

    @Mock
    private PersonRepository personRepository;

    @Mock
    private CountryRepository countryRepository;

    @Spy
    private ProductionMapper productionMapper = new ProductionMapperImpl();

    private Person person;
    private PersonDTO personDTO;
    private Country country;

    private static final Long PERSON_ID = 1L;
    private static final String FULL_NAME = "John Doe";
    private static final String COUNTRY_NAME = "USA";

    @BeforeEach
    void setUp() {
        country = new Country();
        country.setId(1L);
        country.setName(COUNTRY_NAME);

        person = new Person();
        person.setId(PERSON_ID);
        person.setFullName(FULL_NAME);
        person.setBirthDate(LocalDate.of(1990, 1, 1));
        person.setCountry(country);

        personDTO = new PersonDTO(PERSON_ID, FULL_NAME, LocalDate.of(1990, 1, 1), COUNTRY_NAME);
    }

    @Test
    void testGetPersonById_Success() {
        // Given
        when(personRepository.findById(PERSON_ID)).thenReturn(Optional.of(person));

        // When
        PersonDTO result = service.getPersonById(PERSON_ID);

        // Then
        assertNotNull(result);
        assertEquals(PERSON_ID, result.id());
        assertEquals(FULL_NAME, result.fullName());
    }

    @Test
    void testGetPersonById_NotFound() {
        // Given
        when(personRepository.findById(PERSON_ID)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(NotFoundPersonException.class, () -> service.getPersonById(PERSON_ID));
    }

    @Test
    void testGetAllPersons() {
        // Given
        when(personRepository.findAll()).thenReturn(Collections.singletonList(person));

        // When
        List<PersonDTO> results = service.getAllPersons();

        // Then
        assertNotNull(results);
        assertEquals(1, results.size());
        assertEquals(FULL_NAME, results.get(0).fullName());
    }

    @Test
    void testCreatePerson_Success() {
        // Given
        PersonDTO inputDTO = new PersonDTO(null, FULL_NAME, LocalDate.of(1990, 1, 1), COUNTRY_NAME);
        when(personRepository.existsByFullName(FULL_NAME)).thenReturn(false);
        when(countryRepository.findByNameIgnoreCase(COUNTRY_NAME)).thenReturn(Optional.of(country));
        when(personRepository.save(any(Person.class))).thenReturn(person);

        // When
        PersonDTO result = service.createPerson(inputDTO);

        // Then
        assertNotNull(result);
        assertEquals(PERSON_ID, result.id());
        assertEquals(FULL_NAME, result.fullName());
        verify(personRepository).save(any(Person.class));
    }

    @Test
    void testCreatePerson_Duplicate() {
        // Given
        PersonDTO inputDTO = new PersonDTO(null, FULL_NAME, LocalDate.of(1990, 1, 1), COUNTRY_NAME);
        when(personRepository.existsByFullName(FULL_NAME)).thenReturn(true);

        // When & Then
        DuplicatePersonException ex = assertThrows(DuplicatePersonException.class,
                () -> service.createPerson(inputDTO));
        assertTrue(ex.getMessage().contains("already exists"));
        verify(personRepository, never()).save(any());
    }

    @Test
    void testCreatePerson_CountryNotFound() {
        // Given
        PersonDTO inputDTO = new PersonDTO(null, FULL_NAME, LocalDate.of(1990, 1, 1), "Atlantis");
        when(personRepository.existsByFullName(FULL_NAME)).thenReturn(false);
        when(countryRepository.findByNameIgnoreCase("Atlantis")).thenReturn(Optional.empty());
        when(countryRepository.save(any(Country.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(personRepository.save(any(Person.class))).thenReturn(person);

        // When
        PersonDTO result = service.createPerson(inputDTO);

        // Then
        assertNotNull(result);
        assertEquals(PERSON_ID, result.id());
        verify(countryRepository).save(any(Country.class));
        verify(personRepository).save(any(Person.class));
    }

    @Test
    void testUpdatePerson_Success() {
        // Given
        when(personRepository.findById(PERSON_ID)).thenReturn(Optional.of(person));
        when(countryRepository.findByNameIgnoreCase(COUNTRY_NAME)).thenReturn(Optional.of(country));
        when(personRepository.save(any(Person.class))).thenReturn(person);

        // When
        PersonDTO result = service.updatePerson(PERSON_ID, personDTO);

        // Then
        assertNotNull(result);
        verify(personRepository).save(any(Person.class));
    }

    @Test
    void testUpdatePerson_NotFound() {
        // Given
        when(personRepository.findById(PERSON_ID)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(NotFoundPersonException.class, () -> service.updatePerson(PERSON_ID, personDTO));
    }

    @Test
    void testDeletePerson_Success() {
        // Given
        when(personRepository.existsById(PERSON_ID)).thenReturn(true);

        // When
        service.deletePerson(PERSON_ID);

        // Then
        verify(personRepository).deleteById(PERSON_ID);
    }

    @Test
    void testDeletePerson_NotFound() {
        // Given
        when(personRepository.existsById(PERSON_ID)).thenReturn(false);

        // When & Then
        assertThrows(NotFoundPersonException.class, () -> service.deletePerson(PERSON_ID));
    }
}
