package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.MovieLanguage;

public interface MovieLanguageRepository extends JpaRepository<MovieLanguage, Long> {
    boolean existsByMovieIdAndLanguageId(Long movieId, Long languageId);
}
