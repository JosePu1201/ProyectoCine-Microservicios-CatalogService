package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.movieService;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.config.RabbitConfig;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieFinancialDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieFullResponseDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieResponseDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.NotFoundStatusException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.movie.NotFoundMovieException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.movie.MovieMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Status;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie.Movie;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie.MovieFinancial;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.StatusRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.movieRepository.MovieFinancialRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.movieRepository.MovieRepository;
import com.Proyecto2.AyD2.Microservicio.events.NewMovieEvent;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MovieServiceImplements implements MovieService {
    private final MovieRepository movieRepository;
    private final MovieFinancialRepository financialRepository;
    private final MovieMapper movieMapper;
    private final RabbitTemplate rabbitTemplate;
    private final StatusRepository statusRepository;

    /**
     * Obtiene una película por su ID, lanzando excepción si no existe.
     */
    @Override
    public MovieResponseDTO getMovieById(Long id) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new NotFoundMovieException("Movie not found"));
        MovieFinancial financial = financialRepository.findByMovieId(id).orElseGet(MovieFinancial::new);
        return movieMapper.toMovieResponseDTO(movie, financial);
    }

    /**
     * Obtiene todas las películas con sus datos financieros.
     */
    @Override
    public List<MovieResponseDTO> getAllMovies() {
        List<Movie> movies = movieRepository.findAll();
        return movies.stream()
                .map(movie -> {
                    MovieFinancial fin = financialRepository.findByMovieId(movie.getId())
                            .orElseGet(MovieFinancial::new);
                    return movieMapper.toMovieResponseDTO(movie, fin);
                })
                .collect(Collectors.toList());
    }

    /**
     * Obtiene todas las películas con todas sus relaciones (Full).
     */
    @Override
    @Transactional(readOnly = true)
    public List<com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieFullResponseDTO> getAllMoviesFull() {
        List<Movie> movies = movieRepository.findFull();
        return movies.stream()
                .map(movieMapper::toMovieFullResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public MovieFullResponseDTO getMovieByIdFull(Long id) {
        Movie movie = movieRepository.findFullById(id).orElseThrow(() -> new NotFoundMovieException("Movie not found"));
        return movieMapper.toMovieFullResponseDTO(movie);
    }

    /**
     * Crea una película y sus datos financieros de forma transaccional.
     */
    @Override
    @Transactional
    public MovieResponseDTO createMovie(MovieResponseDTO movieDto, MovieFinancialDTO financialDto) {
        Movie existingMovie = movieRepository.findByTitle(movieDto.title());
        if (existingMovie != null) {
            throw new IllegalArgumentException("A movie with the same title already exists");
        }
        Movie movie = movieMapper.toMovie(movieDto);
        movie.setId(null);
        if (financialDto != null) {
            MovieFinancial financial = movieMapper.toMovieFinancial(financialDto);
            financial.setMovie(movie);
            movie.setFinancialData(financial);
        }

        Movie savedMovie = movieRepository.save(movie);
        MovieFinancial financialToSave = movie.getFinancialData();

        if (financialToSave != null) {
            financialRepository.save(financialToSave);
        } else {
            financialToSave = new MovieFinancial();
        }
        sendEventReport(savedMovie.getId(),
                savedMovie.getTitle(), RabbitConfig.MOVIE_CREATED_ROUTING_KEY);
        return movieMapper.toMovieResponseDTO(savedMovie, financialToSave);
    }

    /**
     * Elimina una película por su ID, validando existencia.
     */
    @Override
    @Transactional
    public void deleteMovie(Long id) {
        Optional<Status> status = statusRepository.findById((long) 5);
        if (status.isEmpty()) {
            throw new NotFoundStatusException("Status not found");
        }
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new NotFoundMovieException("Movie not found"));
        movie.setStatus(status.get());
        movieRepository.save(movie);
    }

    /**
     * Actualiza una película existente por su ID, validando existencia y campos
     * nulos.
     */
    @Override
    @Transactional
    public MovieResponseDTO updateMovie(Long id, MovieResponseDTO movieDto) {
        if (movieDto == null) {
            throw new IllegalArgumentException("El DTO de película no puede ser nulo");
        }
        Movie existing = movieRepository.findById(id)
                .orElseThrow(() -> new NotFoundMovieException("Movie not found"));

        String oldTitle = existing.getTitle();
        String newTitle = movieDto.title();
        boolean titleChanged = oldTitle == null ? newTitle != null : !oldTitle.equals(newTitle);

        // Actualizar campos
        existing.setTitle(movieDto.title());
        existing.setSynopsis(movieDto.synopsis());
        existing.setDurationMinutes(movieDto.durationMinutes());
        existing.setReleaseYear(movieDto.releaseYear());

        Movie saved = movieRepository.save(existing);

        // Publicar evento si el título cambió
        if (titleChanged) {
            sendEventReport(id, movieDto.title(), RabbitConfig.MOVIE_UPDATED_ROUTING_KEY);
        }
        // Obtener datos financieros actuales (si existen)
        MovieFinancial financial = financialRepository.findByMovieId(id).orElseGet(MovieFinancial::new);

        return movieMapper.toMovieResponseDTO(saved, financial);
    }

    public void sendEventReport(Long id, String name, String routingKey) {
        rabbitTemplate.convertAndSend(
                RabbitConfig.MOVIE_EXCHANGE,
                routingKey,
                new NewMovieEvent(id, name));
    }

}
