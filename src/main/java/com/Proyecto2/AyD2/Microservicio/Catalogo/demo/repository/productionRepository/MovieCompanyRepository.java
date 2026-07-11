package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.productionRepository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.production.MovieCompany;

@Repository
public interface MovieCompanyRepository extends JpaRepository<MovieCompany, Long> {
    boolean existsByMovieIdAndCompanyIdAndCompanyRoleId(Long movieId, Long companyId, Long companyRoleId);
    List<MovieCompany> findByMovieId(Long movieId);
}
