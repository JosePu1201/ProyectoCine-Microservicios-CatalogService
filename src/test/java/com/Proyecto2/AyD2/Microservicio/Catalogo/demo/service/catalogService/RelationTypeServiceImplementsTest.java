package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.RelationTypeDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.DuplicateRelationTypeException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.NotFoundRelationType;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.catalog.CatalogMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.RelationType;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.RelationTypeRepository;

@ExtendWith(MockitoExtension.class)
class RelationTypeServiceImplementsTest {

    @InjectMocks
    private RelationTypeServiceImplements service;
    @Mock
    private RelationTypeRepository repository;
    @Spy
    private CatalogMapper catalogMapper = org.mapstruct.factory.Mappers.getMapper(CatalogMapper.class);

    @Test
    void testGetRelationTypeByIdFound() {
        RelationType entity = new RelationType(1L, "PARENT");
        when(repository.findById(1L)).thenReturn(Optional.of(entity));
        RelationTypeDTO result = service.getRelationTypeById(1L);
        assertNotNull(result);
        assertEquals(1L, result.id());
        assertEquals("PARENT", result.name());
        verify(repository).findById(1L);
    }

    @Test
    void testGetRelationTypeByIdNotFound() {
        when(repository.findById(2L)).thenReturn(Optional.empty());
        NotFoundRelationType ex = assertThrows(NotFoundRelationType.class, () -> service.getRelationTypeById(2L));
        assertEquals("RelationType not found", ex.getMessage());
        verify(repository).findById(2L);
    }

    @Test
    void testGetAllRelationTypes() {
        List<RelationType> entities = Arrays.asList(new RelationType(1L, "PARENT"), new RelationType(2L, "CHILD"));
        when(repository.findAll()).thenReturn(entities);
        List<RelationTypeDTO> result = service.getAllRelationTypes();
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("PARENT", result.get(0).name());
        assertEquals("CHILD", result.get(1).name());
        verify(repository).findAll();
    }

    @Test
    void testGetAllRelationTypesEmpty() {
        when(repository.findAll()).thenReturn(Collections.emptyList());
        List<RelationTypeDTO> result = service.getAllRelationTypes();
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(repository).findAll();
    }

    @Test
    void testCreateRelationTypeSuccess() {
        RelationTypeDTO dto = new RelationTypeDTO(null, "SIBLING");
        when(repository.existsByNameIgnoreCase("SIBLING")).thenReturn(false);
        RelationType saved = new RelationType(3L, "SIBLING");
        when(repository.save(any(RelationType.class))).thenReturn(saved);
        RelationTypeDTO result = service.createRelationType(dto);
        assertNotNull(result);
        assertEquals(3L, result.id());
        assertEquals("SIBLING", result.name());
        verify(repository).existsByNameIgnoreCase("SIBLING");
        verify(repository).save(any(RelationType.class));
    }

    @Test
    void testCreateRelationTypeDuplicate() {
        RelationTypeDTO dto = new RelationTypeDTO(null, "SIBLING");
        when(repository.existsByNameIgnoreCase("SIBLING")).thenReturn(true);
        DuplicateRelationTypeException ex = assertThrows(DuplicateRelationTypeException.class, () -> service.createRelationType(dto));
        assertEquals("RelationType with name SIBLING already exists", ex.getMessage());
        verify(repository).existsByNameIgnoreCase("SIBLING");
        verify(repository, never()).save(any(RelationType.class));
    }

    @Test
    void testUpdateRelationTypeSuccess() {
        RelationType existing = new RelationType(1L, "PARENT");
        RelationTypeDTO dto = new RelationTypeDTO(null, "UNCLE");
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.existsByNameIgnoreCase("UNCLE")).thenReturn(false);
        existing.setName("UNCLE");
        when(repository.save(any(RelationType.class))).thenReturn(existing);
        RelationTypeDTO result = service.updateRelationType(1L, dto);
        assertNotNull(result);
        assertEquals(1L, result.id());
        assertEquals("UNCLE", result.name());
        verify(repository).findById(1L);
        verify(repository).existsByNameIgnoreCase("UNCLE");
        verify(repository).save(any(RelationType.class));
    }

    @Test
    void testUpdateRelationTypeNotFound() {
        RelationTypeDTO dto = new RelationTypeDTO(null, "UNCLE");
        when(repository.findById(2L)).thenReturn(Optional.empty());
        NotFoundRelationType ex = assertThrows(NotFoundRelationType.class, () -> service.updateRelationType(2L, dto));
        assertEquals("RelationType not found", ex.getMessage());
        verify(repository).findById(2L);
        verify(repository, never()).save(any(RelationType.class));
    }

    @Test
    void testUpdateRelationTypeDuplicateName() {
        RelationType existing = new RelationType(1L, "PARENT");
        RelationTypeDTO dto = new RelationTypeDTO(null, "CHILD");
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.existsByNameIgnoreCase("CHILD")).thenReturn(true);
        DuplicateRelationTypeException ex = assertThrows(DuplicateRelationTypeException.class, () -> service.updateRelationType(1L, dto));
        assertEquals("RelationType with name CHILD already exists", ex.getMessage());
        verify(repository).findById(1L);
        verify(repository).existsByNameIgnoreCase("CHILD");
        verify(repository, never()).save(any(RelationType.class));
    }

    @Test
    void testDeleteRelationTypeSuccess() {
        RelationType existing = new RelationType(1L, "PARENT");
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        doNothing().when(repository).delete(existing);
        service.deleteRelationType(1L);
        verify(repository).findById(1L);
        verify(repository).delete(existing);
    }

    @Test
    void testDeleteRelationTypeNotFound() {
        when(repository.findById(2L)).thenReturn(Optional.empty());
        NotFoundRelationType ex = assertThrows(NotFoundRelationType.class, () -> service.deleteRelationType(2L));
        assertEquals("RelationType not found", ex.getMessage());
        verify(repository).findById(2L);
        verify(repository, never()).delete(any(RelationType.class));
    }
}
