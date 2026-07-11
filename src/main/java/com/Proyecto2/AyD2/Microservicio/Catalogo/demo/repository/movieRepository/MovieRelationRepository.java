package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.movieRepository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie.MovieRelation;

@Repository
public interface MovieRelationRepository extends JpaRepository<MovieRelation, Long> {
    boolean existsByMovieIdAndRelatedMovieId(Long movieId, Long relatedMovieId);
    List<MovieRelation> findByMovieId(Long movieId);
}
