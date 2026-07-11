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

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.StatusDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.DiplicateStatusException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.NotFoundStatusException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.catalog.CatalogMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Status;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.StatusRepository;

@ExtendWith(MockitoExtension.class)
class StatusServiceImplementsTest {

    @InjectMocks
    private StatusServiceImplements service;
    @Mock
    private StatusRepository repository;
    @Spy
    private CatalogMapper catalogMapper = org.mapstruct.factory.Mappers.getMapper(CatalogMapper.class);

    @Test
    void testGetStatusByIdFound() {
        Status status = new Status(1L, "ACTIVE");
        when(repository.findById(1L)).thenReturn(Optional.of(status));
        StatusDTO result = service.getStatusById(1L);
        assertNotNull(result);
        assertEquals(1L, result.id());
        assertEquals("ACTIVE", result.name());
        verify(repository).findById(1L);
    }

    @Test
    void testGetStatusByIdNotFound() {
        when(repository.findById(2L)).thenReturn(Optional.empty());
        NotFoundStatusException ex = assertThrows(NotFoundStatusException.class, () -> service.getStatusById(2L));
        assertEquals("Status no encontrado", ex.getMessage());
        verify(repository).findById(2L);
    }

    @Test
    void testGetAllStatuses() {
        List<Status> statuses = Arrays.asList(new Status(1L, "ACTIVE"), new Status(2L, "INACTIVE"));
        when(repository.findAll()).thenReturn(statuses);
        List<StatusDTO> result = service.getAllStatuses();
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("ACTIVE", result.get(0).name());
        assertEquals("INACTIVE", result.get(1).name());
        verify(repository).findAll();
    }

    @Test
    void testGetAllStatusesEmpty() {
        when(repository.findAll()).thenReturn(Collections.emptyList());
        List<StatusDTO> result = service.getAllStatuses();
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(repository).findAll();
    }

    @Test
    void testCreateStatusSuccess() {
        StatusDTO dto = new StatusDTO(null, "PENDING");
        when(repository.existsByName("PENDING")).thenReturn(false);
        Status saved = new Status(3L, "PENDING");
        when(repository.save(any(Status.class))).thenReturn(saved);
        StatusDTO result = service.createStatus(dto);
        assertNotNull(result);
        assertEquals(3L, result.id());
        assertEquals("PENDING", result.name());
        verify(repository).existsByName("PENDING");
        verify(repository).save(any(Status.class));
    }

    @Test
    void testCreateStatusDuplicate() {
        StatusDTO dto = new StatusDTO(null, "PENDING");
        when(repository.existsByName("PENDING")).thenReturn(true);
        DiplicateStatusException ex = assertThrows(DiplicateStatusException.class, () -> service.createStatus(dto));
        assertEquals("Status with name PENDING already exists", ex.getMessage());
        verify(repository).existsByName("PENDING");
        verify(repository, never()).save(any(Status.class));
    }

    @Test
    void testUpdateStatusSuccess() {
        Status existing = new Status(1L, "ACTIVE");
        StatusDTO dto = new StatusDTO(null, "SUSPENDED");
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.existsByName("SUSPENDED")).thenReturn(false);
        existing.setName("SUSPENDED");
        when(repository.save(any(Status.class))).thenReturn(existing);
        StatusDTO result = service.updateStatus(1L, dto);
        assertNotNull(result);
        assertEquals(1L, result.id());
        assertEquals("SUSPENDED", result.name());
        verify(repository).findById(1L);
        verify(repository).existsByName("SUSPENDED");
        verify(repository).save(any(Status.class));
    }

    @Test
    void testUpdateStatusNotFound() {
        StatusDTO dto = new StatusDTO(null, "SUSPENDED");
        when(repository.findById(2L)).thenReturn(Optional.empty());
        NotFoundStatusException ex = assertThrows(NotFoundStatusException.class, () -> service.updateStatus(2L, dto));
        assertEquals("Status not found", ex.getMessage());
        verify(repository).findById(2L);
        verify(repository, never()).save(any(Status.class));
    }

    @Test
    void testUpdateStatusDuplicateName() {
        Status existing = new Status(1L, "ACTIVE");
        StatusDTO dto = new StatusDTO(null, "INACTIVE");
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.existsByName("INACTIVE")).thenReturn(true);
        DiplicateStatusException ex = assertThrows(DiplicateStatusException.class, () -> service.updateStatus(1L, dto));
        assertEquals("Status with name INACTIVE already exists", ex.getMessage());
        verify(repository).findById(1L);
        verify(repository).existsByName("INACTIVE");
        verify(repository, never()).save(any(Status.class));
    }

    @Test
    void testDeleteStatusSuccess() {
        Status existing = new Status(1L, "ACTIVE");
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        doNothing().when(repository).delete(existing);
        service.deleteStatus(1L);
        verify(repository).findById(1L);
        verify(repository).delete(existing);
    }

    @Test
    void testDeleteStatusNotFound() {
        when(repository.findById(2L)).thenReturn(Optional.empty());
        NotFoundStatusException ex = assertThrows(NotFoundStatusException.class, () -> service.deleteStatus(2L));
        assertEquals("Status no encontrado", ex.getMessage());
        verify(repository).findById(2L);
        verify(repository, never()).delete(any(Status.class));
    }
}
