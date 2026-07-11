package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.productionService;

import java.util.List;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.production.MovieCompanyDTO;

/**
 * Interfaz para el servicio de gestión de empresas asignadas a películas.
 */
public interface MovieCompanyService {
    /**
     * Asigna una empresa con un rol específico a una película.
     */
    MovieCompanyDTO addCompanyToMovie(Long movieId, Long companyId, Long companyRoleId);

    /**
     * Elimina una asignación de empresa a película.
     */
    void removeCompanyFromMovie(Long id);

    /**
     * Obtiene todas las empresas asignadas a una película.
     */
    List<MovieCompanyDTO> getCompaniesByMovieId(Long movieId);
}
