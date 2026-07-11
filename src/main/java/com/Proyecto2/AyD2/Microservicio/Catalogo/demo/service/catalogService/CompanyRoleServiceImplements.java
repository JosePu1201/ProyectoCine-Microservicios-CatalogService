package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.CompanyRoleDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.DuplicateComanyRoleException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.NotFoundCompanyRoleException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.catalog.CatalogMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.CompanyRole;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.CompanyRoleRepository;

import lombok.RequiredArgsConstructor;

/**
 * Implementación de CompanyRoleService para la gestión de roles de compañía.
 */
@Service
@RequiredArgsConstructor
public class CompanyRoleServiceImplements implements CompanyRoleService {
    private final CompanyRoleRepository repository;
    private final CatalogMapper catalogMapper;

    @Override
    @Transactional(readOnly = true)
    public CompanyRoleDTO getCompanyRoleById(Long id) {
        CompanyRole companyRole = repository.findById(id)
                .orElseThrow(() -> new NotFoundCompanyRoleException("CompanyRole not found"));
        return catalogMapper.toCompanyRoleDTO(companyRole);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CompanyRoleDTO> getAllCompanyRoles() {
        return repository.findAll().stream()
                .map(catalogMapper::toCompanyRoleDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public CompanyRoleDTO createCompanyRole(CompanyRoleDTO dto) {
        if (repository.existsByName(dto.name())) {
            throw new DuplicateComanyRoleException("CompanyRole with name " + dto.name() + " already exists");
        }
        CompanyRole companyRole = catalogMapper.toCompanyRole(dto);
        CompanyRole saved = repository.save(companyRole);
        return catalogMapper.toCompanyRoleDTO(saved);
    }

    @Override
    @Transactional
    public CompanyRoleDTO updateCompanyRole(Long id, CompanyRoleDTO dto) {
        CompanyRole existing = repository.findById(id)
                .orElseThrow(() -> new NotFoundCompanyRoleException("CompanyRole not found"));
        if (repository.existsByName(dto.name()) && !existing.getName().equalsIgnoreCase(dto.name())) {
            throw new DuplicateComanyRoleException("CompanyRole with name " + dto.name() + " already exists");
        }
        existing.setName(dto.name());
        CompanyRole updated = repository.save(existing);
        return catalogMapper.toCompanyRoleDTO(updated);
    }

    @Override
    @Transactional
    public void deleteCompanyRole(Long id) {
        CompanyRole existing = repository.findById(id)
                .orElseThrow(() -> new NotFoundCompanyRoleException("CompanyRole not found"));
        repository.delete(existing);
    }
}
