package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.RelationTypeDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.DuplicateRelationTypeException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.NotFoundRelationType;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.catalog.CatalogMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.RelationType;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.RelationTypeRepository;

import lombok.RequiredArgsConstructor;

/**
 * Implementación de RelationTypeService para la gestión de tipos de relación.
 */
@Service
@RequiredArgsConstructor
public class RelationTypeServiceImplements implements RelationTypeService {
    private final RelationTypeRepository repository;
    private final CatalogMapper catalogMapper;

    @Override
    @Transactional(readOnly = true)
    public RelationTypeDTO getRelationTypeById(Long id) {
        RelationType entity = repository.findById(id)
                .orElseThrow(() -> new NotFoundRelationType("RelationType not found"));
        return catalogMapper.toRelationTypeDTO(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RelationTypeDTO> getAllRelationTypes() {
        return repository.findAll().stream()
                .map(catalogMapper::toRelationTypeDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public RelationTypeDTO createRelationType(RelationTypeDTO dto) {
        if (repository.existsByNameIgnoreCase(dto.name())) {
            throw new DuplicateRelationTypeException("RelationType with name " + dto.name() + " already exists");
        }
        RelationType entity = catalogMapper.toRelationType(dto);
        RelationType saved = repository.save(entity);
        return catalogMapper.toRelationTypeDTO(saved);
    }

    @Override
    @Transactional
    public RelationTypeDTO updateRelationType(Long id, RelationTypeDTO dto) {
        RelationType existing = repository.findById(id)
                .orElseThrow(() -> new NotFoundRelationType("RelationType not found"));
        if (repository.existsByNameIgnoreCase(dto.name()) && !existing.getName().equalsIgnoreCase(dto.name())) {
            throw new DuplicateRelationTypeException("RelationType with name " + dto.name() + " already exists");
        }
        existing.setName(dto.name());
        RelationType updated = repository.save(existing);
        return catalogMapper.toRelationTypeDTO(updated);
    }

    @Override
    @Transactional
    public void deleteRelationType(Long id) {
        RelationType existing = repository.findById(id)
                .orElseThrow(() -> new NotFoundRelationType("RelationType not found"));
        repository.delete(existing);
    }
}
