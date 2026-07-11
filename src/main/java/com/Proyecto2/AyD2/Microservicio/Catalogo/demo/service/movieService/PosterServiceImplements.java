package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.movieService;


import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.PosterDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.movie.NotFoundExceptionPoster;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.movie.NotFoundMovieException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.movie.MovieMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie.Movie;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie.Poster;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.movieRepository.MovieRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.movieRepository.PosterRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.storage.FileStorageService;


import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementación de PosterService.
 */
@Service
@RequiredArgsConstructor
public class PosterServiceImplements implements PosterService {

    private final PosterRepository posterRepository;
    private final MovieRepository movieRepository;
    private final FileStorageService fileStorageService;
    private final MovieMapper movieMapper;



    @Override
    public List<PosterDTO> getPostersByMovieId(Long movieId) {
        if (!movieRepository.existsById(movieId)) {
            throw new NotFoundMovieException("Movie not found with ID: " + movieId);
        }
        return posterRepository.findByMovieId(movieId).stream()
                .map(poster -> new PosterDTO(poster.getId(), movieId, poster.getImageUrl()))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public PosterDTO addPosterToMovie(Long movieId, MultipartFile file) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new NotFoundMovieException("Movie not found with ID: " + movieId));

        String imageUrl = fileStorageService.uploadPosterImage(file, movieId, LocalDateTime.now());

        Poster poster = new Poster();
        poster.setMovie(movie);
        poster.setImageUrl(imageUrl);

        Poster savedPoster = posterRepository.save(poster);

        return new PosterDTO(savedPoster.getId(), movieId, savedPoster.getImageUrl());
    }

    @Override
    public void deletePoster(Long id) {
        Poster poster = posterRepository.findById(id)
                .orElseThrow(() -> new NotFoundExceptionPoster("Poster not found with ID: " + id));
        posterRepository.delete(poster);
    }
}
