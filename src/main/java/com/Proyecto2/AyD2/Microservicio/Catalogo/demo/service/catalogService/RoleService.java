package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService;

import java.util.List;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.RoleDTO;

/**
 * Servicio para la gestión de roles en el catálogo de películas.
 */
public interface RoleService {
    RoleDTO getRoleById(Long id);

    List<RoleDTO> getAllRoles();

    RoleDTO createRole(RoleDTO dto);

    RoleDTO updateRole(Long id, RoleDTO dto);

    void deleteRole(Long id);
}
