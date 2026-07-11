package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.productionService;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.production.CompanyDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.production.DuplicateCompanyException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.production.NotFoundCompanyException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.production.ProductionMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.production.Company;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.productionRepository.CompanyRepository;

import lombok.RequiredArgsConstructor;

/**
 * Implementación del servicio CompanyService.
 * Gestiona las empresas de producción cinematográfica.
 */
@Service
@RequiredArgsConstructor
public class CompanyServiceImplements implements CompanyService {

    private final CompanyRepository repository;
    private final ProductionMapper productionMapper;

    @Override
    @Transactional(readOnly = true)
    public CompanyDTO getCompanyById(Long id) {
        return repository.findById(id)
                .map(productionMapper::toCompanyDTO)
                .orElseThrow(() -> new NotFoundCompanyException("Company not found with ID: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CompanyDTO> getAllCompanies() {
        return repository.findAll().stream()
                .map(productionMapper::toCompanyDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public CompanyDTO createCompany(CompanyDTO dto) {
        if (repository.existsByName(dto.name())) {
            throw new DuplicateCompanyException("Company with name " + dto.name() + " already exists");
        }
        Company company = productionMapper.toCompany(dto);
        Company savedCompany = repository.save(company);
        return productionMapper.toCompanyDTO(savedCompany);
    }

    @Override
    @Transactional
    public CompanyDTO updateCompany(Long id, CompanyDTO dto) {
        Company existingCompany = repository.findById(id)
                .orElseThrow(() -> new NotFoundCompanyException("Company not found with ID: " + id));

        // Validar que el nuevo nombre no colisione con otra empresa existente
        if (repository.existsByName(dto.name()) && !existingCompany.getName().equalsIgnoreCase(dto.name())) {
            throw new DuplicateCompanyException("Company with name " + dto.name() + " already exists");
        }

        existingCompany.setName(dto.name());
        Company updatedCompany = repository.save(existingCompany);
        return productionMapper.toCompanyDTO(updatedCompany);
    }

    @Override
    @Transactional
    public void deleteCompany(Long id) {
        if (!repository.existsById(id)) {
            throw new NotFoundCompanyException("Company not found with ID: " + id);
        }
        repository.deleteById(id);
    }
}
