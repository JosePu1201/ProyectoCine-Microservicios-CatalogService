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

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.CompanyRoleDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.DuplicateComanyRoleException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.NotFoundCompanyRoleException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.catalog.CatalogMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.CompanyRole;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.CompanyRoleRepository;

@ExtendWith(MockitoExtension.class)
class CompanyRoleServiceImplementsTest {

    @InjectMocks
    private CompanyRoleServiceImplements service;
    @Mock
    private CompanyRoleRepository repository;
    @Spy
    private CatalogMapper catalogMapper = org.mapstruct.factory.Mappers.getMapper(CatalogMapper.class);

    @Test
    void testGetCompanyRoleByIdFound() {
        CompanyRole companyRole = new CompanyRole(1L, "PRODUCER");
        when(repository.findById(1L)).thenReturn(Optional.of(companyRole));
        CompanyRoleDTO result = service.getCompanyRoleById(1L);
        assertNotNull(result);
        assertEquals(1L, result.id());
        assertEquals("PRODUCER", result.name());
        verify(repository).findById(1L);
    }

    @Test
    void testGetCompanyRoleByIdNotFound() {
        when(repository.findById(2L)).thenReturn(Optional.empty());
        NotFoundCompanyRoleException ex = assertThrows(NotFoundCompanyRoleException.class, () -> service.getCompanyRoleById(2L));
        assertEquals("CompanyRole not found", ex.getMessage());
        verify(repository).findById(2L);
    }

    @Test
    void testGetAllCompanyRoles() {
        List<CompanyRole> roles = Arrays.asList(new CompanyRole(1L, "PRODUCER"), new CompanyRole(2L, "DISTRIBUTOR"));
        when(repository.findAll()).thenReturn(roles);
        List<CompanyRoleDTO> result = service.getAllCompanyRoles();
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("PRODUCER", result.get(0).name());
        assertEquals("DISTRIBUTOR", result.get(1).name());
        verify(repository).findAll();
    }

    @Test
    void testGetAllCompanyRolesEmpty() {
        when(repository.findAll()).thenReturn(Collections.emptyList());
        List<CompanyRoleDTO> result = service.getAllCompanyRoles();
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(repository).findAll();
    }

    @Test
    void testCreateCompanyRoleSuccess() {
        CompanyRoleDTO dto = new CompanyRoleDTO(null, "LICENSOR");
        when(repository.existsByName("LICENSOR")).thenReturn(false);
        CompanyRole saved = new CompanyRole(3L, "LICENSOR");
        when(repository.save(any(CompanyRole.class))).thenReturn(saved);
        CompanyRoleDTO result = service.createCompanyRole(dto);
        assertNotNull(result);
        assertEquals(3L, result.id());
        assertEquals("LICENSOR", result.name());
        verify(repository).existsByName("LICENSOR");
        verify(repository).save(any(CompanyRole.class));
    }

    @Test
    void testCreateCompanyRoleDuplicate() {
        CompanyRoleDTO dto = new CompanyRoleDTO(null, "LICENSOR");
        when(repository.existsByName("LICENSOR")).thenReturn(true);
        DuplicateComanyRoleException ex = assertThrows(DuplicateComanyRoleException.class, () -> service.createCompanyRole(dto));
        assertEquals("CompanyRole with name LICENSOR already exists", ex.getMessage());
        verify(repository).existsByName("LICENSOR");
        verify(repository, never()).save(any(CompanyRole.class));
    }

    @Test
    void testUpdateCompanyRoleSuccess() {
        CompanyRole existing = new CompanyRole(1L, "PRODUCER");
        CompanyRoleDTO dto = new CompanyRoleDTO(null, "AGENT");
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.existsByName("AGENT")).thenReturn(false);
        existing.setName("AGENT");
        when(repository.save(any(CompanyRole.class))).thenReturn(existing);
        CompanyRoleDTO result = service.updateCompanyRole(1L, dto);
        assertNotNull(result);
        assertEquals(1L, result.id());
        assertEquals("AGENT", result.name());
        verify(repository).findById(1L);
        verify(repository).existsByName("AGENT");
        verify(repository).save(any(CompanyRole.class));
    }

    @Test
    void testUpdateCompanyRoleNotFound() {
        CompanyRoleDTO dto = new CompanyRoleDTO(null, "AGENT");
        when(repository.findById(2L)).thenReturn(Optional.empty());
        NotFoundCompanyRoleException ex = assertThrows(NotFoundCompanyRoleException.class, () -> service.updateCompanyRole(2L, dto));
        assertEquals("CompanyRole not found", ex.getMessage());
        verify(repository).findById(2L);
        verify(repository, never()).save(any(CompanyRole.class));
    }

    @Test
    void testUpdateCompanyRoleDuplicateName() {
        CompanyRole existing = new CompanyRole(1L, "PRODUCER");
        CompanyRoleDTO dto = new CompanyRoleDTO(null, "DISTRIBUTOR");
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.existsByName("DISTRIBUTOR")).thenReturn(true);
        DuplicateComanyRoleException ex = assertThrows(DuplicateComanyRoleException.class, () -> service.updateCompanyRole(1L, dto));
        assertEquals("CompanyRole with name DISTRIBUTOR already exists", ex.getMessage());
        verify(repository).findById(1L);
        verify(repository).existsByName("DISTRIBUTOR");
        verify(repository, never()).save(any(CompanyRole.class));
    }

    @Test
    void testDeleteCompanyRoleSuccess() {
        CompanyRole existing = new CompanyRole(1L, "PRODUCER");
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        doNothing().when(repository).delete(existing);
        service.deleteCompanyRole(1L);
        verify(repository).findById(1L);
        verify(repository).delete(existing);
    }

    @Test
    void testDeleteCompanyRoleNotFound() {
        when(repository.findById(2L)).thenReturn(Optional.empty());
        NotFoundCompanyRoleException ex = assertThrows(NotFoundCompanyRoleException.class, () -> service.deleteCompanyRole(2L));
        assertEquals("CompanyRole not found", ex.getMessage());
        verify(repository).findById(2L);
        verify(repository, never()).delete(any(CompanyRole.class));
    }
}
