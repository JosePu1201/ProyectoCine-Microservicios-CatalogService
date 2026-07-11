package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.movieRepository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie.Movie;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {

    List<Movie> findByTitleContainingIgnoreCase(String title);

    List<Movie> findByReleaseYear(Integer releaseYear);

    @Query("SELECT m FROM Movie m JOIN m.genres g WHERE g.id = :genreId")
    List<Movie> findByGenreId(@Param("genreId") Long genreId);

    Movie findByTitle(String title);

    @Query("SELECT m FROM Movie m WHERE m.status.name!='Canceled'")
    List<Movie> findFull();

    @Query("SELECT m FROM Movie m WHERE m.id = :id AND m.status.name!='Canceled'")
    Optional<Movie> findFullById(Long id);
}
