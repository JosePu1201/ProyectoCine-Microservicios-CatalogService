package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.movieRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie.Poster;

@Repository
public interface PosterRepository extends JpaRepository<Poster, Long> {
    List<Poster> findByMovieId(Long movieId);
}
