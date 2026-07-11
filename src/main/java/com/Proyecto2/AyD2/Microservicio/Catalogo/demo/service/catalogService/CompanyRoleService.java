package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService;

import java.util.List;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.CompanyRoleDTO;

/**
 * Servicio para la gestión de roles de compañía en el catálogo de películas.
 */
public interface CompanyRoleService {

    CompanyRoleDTO getCompanyRoleById(Long id);

    List<CompanyRoleDTO> getAllCompanyRoles();

    CompanyRoleDTO createCompanyRole(CompanyRoleDTO dto);

    CompanyRoleDTO updateCompanyRole(Long id, CompanyRoleDTO dto);


    void deleteCompanyRole(Long id);
}
