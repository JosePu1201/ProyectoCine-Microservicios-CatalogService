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

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.RoleDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.DuplicatedRolException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.RolNotFoundException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.catalog.CatalogMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Role;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.RoleRepository;

@ExtendWith(MockitoExtension.class)
class RoleServiceImplementsTest {

    @InjectMocks
    private RoleServiceImplements service;
    @Mock
    private RoleRepository repository;
    @Spy
    private final CatalogMapper catalogMapper = org.mapstruct.factory.Mappers.getMapper(CatalogMapper.class);

    @Test
    void testGetRoleByIdFound() {
        Role role = new Role(1L, "ADMIN");
        when(repository.findById(1L)).thenReturn(Optional.of(role));
        RoleDTO result = service.getRoleById(1L);
        assertNotNull(result);
        assertEquals(1L, result.id());
        assertEquals("ADMIN", result.name());
        verify(repository).findById(1L);
    }

    @Test
    void testGetRoleByIdNotFound() {
        when(repository.findById(2L)).thenReturn(Optional.empty());
        RolNotFoundException ex = assertThrows(RolNotFoundException.class, () -> service.getRoleById(2L));
        assertEquals("Role not found with id: 2", ex.getMessage());
        verify(repository).findById(2L);
    }

    @Test
    void testGetAllRoles() {
        List<Role> roles = Arrays.asList(new Role(1L, "ADMIN"), new Role(2L, "USER"));
        when(repository.findAll()).thenReturn(roles);
        List<RoleDTO> result = service.getAllRoles();
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("ADMIN", result.get(0).name());
        assertEquals("USER", result.get(1).name());
        verify(repository).findAll();
    }

    @Test
    void testGetAllRolesEmpty() {
        when(repository.findAll()).thenReturn(Collections.emptyList());
        List<RoleDTO> result = service.getAllRoles();
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(repository).findAll();
    }

    @Test
    void testCreateRoleSuccess() {
        RoleDTO dto = new RoleDTO(null, "MANAGER");
        when(repository.existsByNameIgnoreCase("MANAGER")).thenReturn(false);
        Role saved = new Role(3L, "MANAGER");
        when(repository.save(any(Role.class))).thenReturn(saved);
        RoleDTO result = service.createRole(dto);
        assertNotNull(result);
        assertEquals(3L, result.id());
        assertEquals("MANAGER", result.name());
        verify(repository).existsByNameIgnoreCase("MANAGER");
        verify(repository).save(any(Role.class));
    }

    @Test
    void testCreateRoleDuplicate() {
        RoleDTO dto = new RoleDTO(null, "MANAGER");
        when(repository.existsByNameIgnoreCase("MANAGER")).thenReturn(true);
        DuplicatedRolException ex = assertThrows(DuplicatedRolException.class, () -> service.createRole(dto));
        assertEquals("Role with name MANAGER already exists", ex.getMessage());
        verify(repository).existsByNameIgnoreCase("MANAGER");
        verify(repository, never()).save(any(Role.class));
    }

    @Test
    void testUpdateRoleSuccess() {
        Role existing = new Role(1L, "ADMIN");
        RoleDTO dto = new RoleDTO(null, "SUPERVISOR");
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        existing.setName("SUPERVISOR");
        when(repository.save(any(Role.class))).thenReturn(existing);
        RoleDTO result = service.updateRole(1L, dto);
        assertNotNull(result);
        assertEquals(1L, result.id());
        assertEquals("SUPERVISOR", result.name());
        verify(repository).findById(1L);
        verify(repository).save(any(Role.class));
    }

    @Test
    void testUpdateRoleNotFound() {
        RoleDTO dto = new RoleDTO(null, "SUPERVISOR");
        when(repository.findById(2L)).thenReturn(Optional.empty());
        RolNotFoundException ex = assertThrows(RolNotFoundException.class, () -> service.updateRole(2L, dto));
        assertEquals("Role not found with id: 2", ex.getMessage());
        verify(repository).findById(2L);
        verify(repository, never()).save(any(Role.class));
    }

    @Test
    void testDeleteRoleSuccess() {
        Role existing = new Role(1L, "ADMIN");
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        doNothing().when(repository).delete(existing);
        service.deleteRole(1L);
        verify(repository).findById(1L);
        verify(repository).delete(existing);
    }

    @Test
    void testDeleteRoleNotFound() {
        when(repository.findById(2L)).thenReturn(Optional.empty());
        RolNotFoundException ex = assertThrows(RolNotFoundException.class, () -> service.deleteRole(2L));
        assertEquals("Role not found with id: 2", ex.getMessage());
        verify(repository).findById(2L);
        verify(repository, never()).delete(any(Role.class));
    }
}
