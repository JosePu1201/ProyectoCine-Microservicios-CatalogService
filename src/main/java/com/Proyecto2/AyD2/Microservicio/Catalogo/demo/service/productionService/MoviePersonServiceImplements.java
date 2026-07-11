package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.productionService;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.production.MoviePersonDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.production.DuplicateMoviePersonException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.production.NotFoundMoviePersonException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.production.ProductionMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Role;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie.Movie;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.production.MoviePerson;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.production.Person;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.RoleRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.movieRepository.MovieRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.productionRepository.MoviePersonRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.productionRepository.PersonRepository;

import lombok.RequiredArgsConstructor;

/**
 * Implementación del servicio MoviePersonService.
 * Gestiona la asociación de personas y roles a películas.
 */
@Service
@RequiredArgsConstructor
public class MoviePersonServiceImplements implements MoviePersonService {

    private final MoviePersonRepository moviePersonRepository;
    private final MovieRepository movieRepository;
    private final PersonRepository personRepository;
    private final RoleRepository roleRepository;
    private final ProductionMapper productionMapper;

    @Override
    @Transactional
    public MoviePersonDTO addPersonToMovie(Long movieId, Long personId, Long roleId, String characterName) {
        // VALIDACIÓN 1: Verificar que el movieId exista
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found with ID: " + movieId));

        // VALIDACIÓN 2: Verificar que el personId exista
        Person person = personRepository.findById(personId)
                .orElseThrow(() -> new RuntimeException("Person not found with ID: " + personId));

        // VALIDACIÓN 3: Verificar que el roleId exista
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Role not found with ID: " + roleId));

        // VALIDACIÓN 4: Verificar duplicados (misma persona, mismo rol, misma película)
        if (moviePersonRepository.existsByMovieIdAndPersonIdAndRoleId(movieId, personId, roleId)) {
            throw new DuplicateMoviePersonException("Person already has this role in the movie");
        }

        MoviePerson moviePerson = new MoviePerson();
        moviePerson.setMovie(movie);
        moviePerson.setPerson(person);
        moviePerson.setRole(role);
        moviePerson.setCharacterName(characterName);

        MoviePerson saved = moviePersonRepository.save(moviePerson);
        return productionMapper.toMoviePersonDTO(saved);
    }

    @Override
    @Transactional
    public void removePersonFromMovie(Long id) {
        if (!moviePersonRepository.existsById(id)) {
            throw new NotFoundMoviePersonException("Movie-Person assignment not found with ID: " + id);
        }
        moviePersonRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MoviePersonDTO> getPersonsByMovieId(Long movieId) {
        return moviePersonRepository.findByMovieId(movieId).stream()
                .map(productionMapper::toMoviePersonDTO)
                .collect(Collectors.toList());
    }
}
