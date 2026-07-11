package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.productionService;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.production.MovieCompanyDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.production.DuplicateMovieCompanyException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.production.NotFoundMovieCompanyException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.production.ProductionMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.production.ProductionMapperImpl;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.CompanyRole;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie.Movie;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.production.Company;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.production.MovieCompany;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.CompanyRoleRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.movieRepository.MovieRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.productionRepository.CompanyRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.productionRepository.MovieCompanyRepository;

/**
 * Pruebas unitarias para MovieCompanyServiceImplements siguiendo la metodología TDD.
 */
@ExtendWith(MockitoExtension.class)
class MovieCompanyServiceImplementsTest {

    @InjectMocks
    private MovieCompanyServiceImplements service;

    @Mock
    private MovieCompanyRepository movieCompanyRepository;

    @Mock
    private MovieRepository movieRepository;

    @Mock
    private CompanyRepository companyRepository;

    @Mock
    private CompanyRoleRepository companyRoleRepository;

    @Spy
    private ProductionMapper productionMapper = new ProductionMapperImpl();

    private Movie movie;
    private Company company;
    private CompanyRole companyRole;
    private MovieCompany movieCompany;

    private static final Long MOVIE_ID = 1L;
    private static final Long COMPANY_ID = 1L;
    private static final Long ROLE_ID = 1L;
    private static final Long MOVIE_COMPANY_ID = 1L;

    @BeforeEach
    void setUp() {
        movie = new Movie();
        movie.setId(MOVIE_ID);

        company = new Company();
        company.setId(COMPANY_ID);
        company.setName("Warner Bros");

        companyRole = new CompanyRole();
        companyRole.setId(ROLE_ID);
        companyRole.setName("Productora");

        movieCompany = new MovieCompany();
        movieCompany.setId(MOVIE_COMPANY_ID);
        movieCompany.setMovie(movie);
        movieCompany.setCompany(company);
        movieCompany.setCompanyRole(companyRole);
    }

    @Test
    void testAddCompanyToMovie_Success() {
        // Given
        when(movieRepository.findById(MOVIE_ID)).thenReturn(Optional.of(movie));
        when(companyRepository.findById(COMPANY_ID)).thenReturn(Optional.of(company));
        when(companyRoleRepository.findById(ROLE_ID)).thenReturn(Optional.of(companyRole));
        when(movieCompanyRepository.existsByMovieIdAndCompanyIdAndCompanyRoleId(MOVIE_ID, COMPANY_ID, ROLE_ID)).thenReturn(false);
        when(movieCompanyRepository.save(any(MovieCompany.class))).thenReturn(movieCompany);

        // When
        MovieCompanyDTO result = service.addCompanyToMovie(MOVIE_ID, COMPANY_ID, ROLE_ID);

        // Then
        assertNotNull(result);
        assertEquals(MOVIE_COMPANY_ID, result.id());
        assertEquals("Warner Bros", result.companyName());
        assertEquals("Productora", result.companyRole());
        verify(movieCompanyRepository).save(any(MovieCompany.class));
    }

    @Test
    void testAddCompanyToMovie_MovieNotFound() {
        // Given
        when(movieRepository.findById(MOVIE_ID)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(RuntimeException.class, () -> service.addCompanyToMovie(MOVIE_ID, COMPANY_ID, ROLE_ID));
    }

    @Test
    void testAddCompanyToMovie_CompanyNotFound() {
        // Given
        when(movieRepository.findById(MOVIE_ID)).thenReturn(Optional.of(movie));
        when(companyRepository.findById(COMPANY_ID)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(RuntimeException.class, () -> service.addCompanyToMovie(MOVIE_ID, COMPANY_ID, ROLE_ID));
    }

    @Test
    void testAddCompanyToMovie_RoleNotFound() {
        // Given
        when(movieRepository.findById(MOVIE_ID)).thenReturn(Optional.of(movie));
        when(companyRepository.findById(COMPANY_ID)).thenReturn(Optional.of(company));
        when(companyRoleRepository.findById(ROLE_ID)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(RuntimeException.class, () -> service.addCompanyToMovie(MOVIE_ID, COMPANY_ID, ROLE_ID));
    }

    @Test
    void testAddCompanyToMovie_Duplicate() {
        // Given
        when(movieRepository.findById(MOVIE_ID)).thenReturn(Optional.of(movie));
        when(companyRepository.findById(COMPANY_ID)).thenReturn(Optional.of(company));
        when(companyRoleRepository.findById(ROLE_ID)).thenReturn(Optional.of(companyRole));
        when(movieCompanyRepository.existsByMovieIdAndCompanyIdAndCompanyRoleId(MOVIE_ID, COMPANY_ID, ROLE_ID)).thenReturn(true);

        // When & Then
        DuplicateMovieCompanyException ex = assertThrows(DuplicateMovieCompanyException.class, 
            () -> service.addCompanyToMovie(MOVIE_ID, COMPANY_ID, ROLE_ID));
        
        verify(movieCompanyRepository, never()).save(any());
    }

    @Test
    void testRemoveCompanyFromMovie_Success() {
        // Given
        when(movieCompanyRepository.existsById(MOVIE_COMPANY_ID)).thenReturn(true);

        // When
        service.removeCompanyFromMovie(MOVIE_COMPANY_ID);

        // Then
        verify(movieCompanyRepository).deleteById(MOVIE_COMPANY_ID);
    }

    @Test
    void testRemoveCompanyFromMovie_NotFound() {
        // Given
        when(movieCompanyRepository.existsById(MOVIE_COMPANY_ID)).thenReturn(false);

        // When & Then
        assertThrows(NotFoundMovieCompanyException.class, () -> service.removeCompanyFromMovie(MOVIE_COMPANY_ID));
    }

    @Test
    void testGetCompaniesByMovieId_Success() {
        // Given
        when(movieCompanyRepository.findByMovieId(MOVIE_ID)).thenReturn(Collections.singletonList(movieCompany));

        // When
        List<MovieCompanyDTO> results = service.getCompaniesByMovieId(MOVIE_ID);

        // Then
        assertNotNull(results);
        assertEquals(1, results.size());
        assertEquals(MOVIE_COMPANY_ID, results.get(0).id());
    }
}
