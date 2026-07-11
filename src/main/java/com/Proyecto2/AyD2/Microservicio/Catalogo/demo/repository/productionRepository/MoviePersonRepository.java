package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.productionRepository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.production.MoviePerson;

@Repository
public interface MoviePersonRepository extends JpaRepository<MoviePerson, Long> {
    boolean existsByMovieIdAndPersonIdAndRoleId(Long movieId, Long personId, Long roleId);
    List<MoviePerson> findByMovieId(Long movieId);
}