package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.productionService;

import java.util.List;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.production.CompanyDTO;

/**
 * Interfaz para el servicio de gestión de empresas de producción.
 */
public interface CompanyService {
    /**
     * Obtiene una empresa por su ID.
     */
    CompanyDTO getCompanyById(Long id);

    /**
     * Obtiene todas las empresas.
     */
    List<CompanyDTO> getAllCompanies();

    /**
     * Crea una nueva empresa.
     */
    CompanyDTO createCompany(CompanyDTO dto);

    /**
     * Actualiza una empresa existente.
     */
    CompanyDTO updateCompany(Long id, CompanyDTO dto);

    /**
     * Elimina una empresa.
     */
    void deleteCompany(Long id);
}
