package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.productionService;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.production.MovieCompanyDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.production.DuplicateMovieCompanyException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.production.NotFoundMovieCompanyException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.production.ProductionMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.CompanyRole;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie.Movie;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.production.Company;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.production.MovieCompany;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.CompanyRoleRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.movieRepository.MovieRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.productionRepository.CompanyRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.productionRepository.MovieCompanyRepository;

import lombok.RequiredArgsConstructor;

/**
 * Implementación del servicio MovieCompanyService.
 * Gestiona la asociación de empresas y sus roles a películas.
 */
@Service
@RequiredArgsConstructor
public class MovieCompanyServiceImplements implements MovieCompanyService {

    private final MovieCompanyRepository movieCompanyRepository;
    private final MovieRepository movieRepository;
    private final CompanyRepository companyRepository;
    private final CompanyRoleRepository companyRoleRepository;
    private final ProductionMapper productionMapper;

    @Override
    @Transactional
    public MovieCompanyDTO addCompanyToMovie(Long movieId, Long companyId, Long companyRoleId) {
        // VALIDACIÓN 1: Verificar que el movieId exista
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found with ID: " + movieId));

        // VALIDACIÓN 2: Verificar que el companyId exista
        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new RuntimeException("Company not found with ID: " + companyId));

        // VALIDACIÓN 3: Verificar que el companyRoleId exista
        CompanyRole companyRole = companyRoleRepository.findById(companyRoleId)
                .orElseThrow(() -> new RuntimeException("Company role not found with ID: " + companyRoleId));

        // VALIDACIÓN 4: Verificar duplicados (misma empresa, mismo rol, misma película)
        if (movieCompanyRepository.existsByMovieIdAndCompanyIdAndCompanyRoleId(movieId, companyId, companyRoleId)) {
            throw new DuplicateMovieCompanyException("Company already has this role in the movie");
        }

        MovieCompany movieCompany = new MovieCompany();
        movieCompany.setMovie(movie);
        movieCompany.setCompany(company);
        movieCompany.setCompanyRole(companyRole);

        MovieCompany saved = movieCompanyRepository.save(movieCompany);
        return productionMapper.toMovieCompanyDTO(saved);
    }

    @Override
    @Transactional
    public void removeCompanyFromMovie(Long id) {
        if (!movieCompanyRepository.existsById(id)) {
            throw new NotFoundMovieCompanyException("Movie-Company assignment not found with ID: " + id);
        }
        movieCompanyRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovieCompanyDTO> getCompaniesByMovieId(Long movieId) {
        return movieCompanyRepository.findByMovieId(movieId).stream()
                .map(productionMapper::toMovieCompanyDTO)
                .collect(Collectors.toList());
    }
}
