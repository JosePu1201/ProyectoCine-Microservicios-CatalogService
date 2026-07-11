package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService;

import java.util.List;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.RelationTypeDTO;

/**
 * Servicio para la gestión de tipos de relación en el catálogo de películas.
 */
public interface RelationTypeService {

    RelationTypeDTO getRelationTypeById(Long id);

    List<RelationTypeDTO> getAllRelationTypes();

    RelationTypeDTO createRelationType(RelationTypeDTO dto);

    RelationTypeDTO updateRelationType(Long id, RelationTypeDTO dto);
    void deleteRelationType(Long id);
}
