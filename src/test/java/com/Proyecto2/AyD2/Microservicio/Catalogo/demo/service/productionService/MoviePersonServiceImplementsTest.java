package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.productionService;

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

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.production.MoviePersonDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.production.DuplicateMoviePersonException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.production.NotFoundMoviePersonException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.production.ProductionMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.production.ProductionMapperImpl;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Role;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie.Movie;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.production.MoviePerson;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.production.Person;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.RoleRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.movieRepository.MovieRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.productionRepository.MoviePersonRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.productionRepository.PersonRepository;

/**
 * Pruebas unitarias para MoviePersonServiceImplements siguiendo la metodología TDD.
 */
@ExtendWith(MockitoExtension.class)
class MoviePersonServiceImplementsTest {

    @InjectMocks
    private MoviePersonServiceImplements service;

    @Mock
    private MoviePersonRepository moviePersonRepository;

    @Mock
    private MovieRepository movieRepository;

    @Mock
    private PersonRepository personRepository;

    @Mock
    private RoleRepository roleRepository;

    @Spy
    private ProductionMapper productionMapper = new ProductionMapperImpl();

    private Movie movie;
    private Person person;
    private Role role;
    private MoviePerson moviePerson;

    private static final Long MOVIE_ID = 1L;
    private static final Long PERSON_ID = 1L;
    private static final Long ROLE_ID = 1L;
    private static final Long MOVIE_PERSON_ID = 1L;
    private static final String CHARACTER_NAME = "Batman";

    @BeforeEach
    void setUp() {
        movie = new Movie();
        movie.setId(MOVIE_ID);

        person = new Person();
        person.setId(PERSON_ID);
        person.setFullName("Christian Bale");

        role = new Role();
        role.setId(ROLE_ID);
        role.setName("Actor");

        moviePerson = new MoviePerson();
        moviePerson.setId(MOVIE_PERSON_ID);
        moviePerson.setMovie(movie);
        moviePerson.setPerson(person);
        moviePerson.setRole(role);
        moviePerson.setCharacterName(CHARACTER_NAME);
    }

    @Test
    void testAddPersonToMovie_Success() {
        // Given
        when(movieRepository.findById(MOVIE_ID)).thenReturn(Optional.of(movie));
        when(personRepository.findById(PERSON_ID)).thenReturn(Optional.of(person));
        when(roleRepository.findById(ROLE_ID)).thenReturn(Optional.of(role));
        when(moviePersonRepository.existsByMovieIdAndPersonIdAndRoleId(MOVIE_ID, PERSON_ID, ROLE_ID)).thenReturn(false);
        when(moviePersonRepository.save(any(MoviePerson.class))).thenReturn(moviePerson);

        // When
        MoviePersonDTO result = service.addPersonToMovie(MOVIE_ID, PERSON_ID, ROLE_ID, CHARACTER_NAME);

        // Then
        assertNotNull(result);
        assertEquals(MOVIE_PERSON_ID, result.id());
        assertEquals("Christian Bale", result.fullName());
        assertEquals("Actor", result.role());
        assertEquals(CHARACTER_NAME, result.characterName());
        verify(moviePersonRepository).save(any(MoviePerson.class));
    }

    @Test
    void testAddPersonToMovie_MovieNotFound() {
        // Given
        when(movieRepository.findById(MOVIE_ID)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(RuntimeException.class, () -> service.addPersonToMovie(MOVIE_ID, PERSON_ID, ROLE_ID, CHARACTER_NAME));
    }

    @Test
    void testAddPersonToMovie_PersonNotFound() {
        // Given
        when(movieRepository.findById(MOVIE_ID)).thenReturn(Optional.of(movie));
        when(personRepository.findById(PERSON_ID)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(RuntimeException.class, () -> service.addPersonToMovie(MOVIE_ID, PERSON_ID, ROLE_ID, CHARACTER_NAME));
    }

    @Test
    void testAddPersonToMovie_RoleNotFound() {
        // Given
        when(movieRepository.findById(MOVIE_ID)).thenReturn(Optional.of(movie));
        when(personRepository.findById(PERSON_ID)).thenReturn(Optional.of(person));
        when(roleRepository.findById(ROLE_ID)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(RuntimeException.class, () -> service.addPersonToMovie(MOVIE_ID, PERSON_ID, ROLE_ID, CHARACTER_NAME));
    }

    @Test
    void testAddPersonToMovie_Duplicate() {
        // Given
        when(movieRepository.findById(MOVIE_ID)).thenReturn(Optional.of(movie));
        when(personRepository.findById(PERSON_ID)).thenReturn(Optional.of(person));
        when(roleRepository.findById(ROLE_ID)).thenReturn(Optional.of(role));
        when(moviePersonRepository.existsByMovieIdAndPersonIdAndRoleId(MOVIE_ID, PERSON_ID, ROLE_ID)).thenReturn(true);

        // When & Then
        DuplicateMoviePersonException ex = assertThrows(DuplicateMoviePersonException.class, 
            () -> service.addPersonToMovie(MOVIE_ID, PERSON_ID, ROLE_ID, CHARACTER_NAME));
        
        verify(moviePersonRepository, never()).save(any());
    }

    @Test
    void testRemovePersonFromMovie_Success() {
        // Given
        when(moviePersonRepository.existsById(MOVIE_PERSON_ID)).thenReturn(true);

        // When
        service.removePersonFromMovie(MOVIE_PERSON_ID);

        // Then
        verify(moviePersonRepository).deleteById(MOVIE_PERSON_ID);
    }

    @Test
    void testRemovePersonFromMovie_NotFound() {
        // Given
        when(moviePersonRepository.existsById(MOVIE_PERSON_ID)).thenReturn(false);

        // When & Then
        assertThrows(NotFoundMoviePersonException.class, () -> service.removePersonFromMovie(MOVIE_PERSON_ID));
    }

    @Test
    void testGetPersonsByMovieId_Success() {
        // Given
        when(moviePersonRepository.findByMovieId(MOVIE_ID)).thenReturn(Collections.singletonList(moviePerson));

        // When
        List<MoviePersonDTO> results = service.getPersonsByMovieId(MOVIE_ID);

        // Then
        assertNotNull(results);
        assertEquals(1, results.size());
        assertEquals(MOVIE_PERSON_ID, results.get(0).id());
    }
}
