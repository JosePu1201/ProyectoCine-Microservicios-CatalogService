package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.movieRepository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie.MovieFinancial;

@Repository
public interface MovieFinancialRepository extends JpaRepository<MovieFinancial, Long> {
    // Método personalizado para encontrar MovieFinancial por movieId
    Optional<MovieFinancial> findByMovieId(Long movieId);
}
