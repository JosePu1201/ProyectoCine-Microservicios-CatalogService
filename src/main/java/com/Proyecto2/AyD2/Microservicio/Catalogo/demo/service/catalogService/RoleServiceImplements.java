package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.RoleDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.DuplicatedRolException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.RolNotFoundException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.catalog.CatalogMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Role;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.RoleRepository;

import lombok.RequiredArgsConstructor;

/**
 * Implementación de RoleService para la gestión de roles.
 */
@Service
@RequiredArgsConstructor
public class RoleServiceImplements implements RoleService {
    private final RoleRepository repository;
    private final CatalogMapper catalogMapper;

    @Override
    @Transactional(readOnly = true)
    public RoleDTO getRoleById(Long id) {
        Role role = repository.findById(id)
                .orElseThrow(() -> new RolNotFoundException("Role not found with id: " + id));
        return catalogMapper.toRoleDTO(role);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoleDTO> getAllRoles() {
        return repository.findAll().stream()
                .map(catalogMapper::toRoleDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public RoleDTO createRole(RoleDTO dto) {
        if (repository.existsByNameIgnoreCase(dto.name())) {
            throw new DuplicatedRolException("Role with name " + dto.name() + " already exists");
        }
        Role role = catalogMapper.toRole(dto);
        Role saved = repository.save(role);
        return catalogMapper.toRoleDTO(saved);
    }

    @Override
    @Transactional
    public RoleDTO updateRole(Long id, RoleDTO dto) {
        Role existing = repository.findById(id)
                .orElseThrow(() -> new RolNotFoundException("Role not found with id: " + id));
        existing.setName(dto.name());
        Role updated = repository.save(existing);
        return catalogMapper.toRoleDTO(updated);
    }

    @Override
    @Transactional
    public void deleteRole(Long id) {
        Role existing = repository.findById(id)
                .orElseThrow(() -> new RolNotFoundException("Role not found with id: " + id));
        repository.delete(existing);
    }
}
