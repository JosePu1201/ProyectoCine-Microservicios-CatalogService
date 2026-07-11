package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.MovieGenre;

public interface MovieGenreRepository extends JpaRepository<MovieGenre, Long> {
    boolean existsByMovieIdAndGenreId(Long movieId, Long genreId);
}
