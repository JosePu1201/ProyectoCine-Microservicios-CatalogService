package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService;

import java.util.List;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.StatusDTO;

/**
 * Servicio para la gestión de estados en el catálogo de películas.
 */
public interface StatusService {
    /**
     * Obtiene un estado por su ID.
     */
    StatusDTO getStatusById(Long id);

    /**
     * Obtiene todos los estados.
     */
    List<StatusDTO> getAllStatuses();

    /**
     * Crea un nuevo estado.
     */
    StatusDTO createStatus(StatusDTO dto);

    /**
     * Actualiza un estado existente.
     */
    StatusDTO updateStatus(Long id, StatusDTO dto);

    /**
     * Elimina un estado por su ID.
     */
    void deleteStatus(Long id);
}
