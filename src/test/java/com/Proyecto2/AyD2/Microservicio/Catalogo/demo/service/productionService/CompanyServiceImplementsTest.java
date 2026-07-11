package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.productionService;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.production.CompanyDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.production.DuplicateCompanyException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.production.NotFoundCompanyException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.production.ProductionMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.production.ProductionMapperImpl;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.production.Company;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.productionRepository.CompanyRepository;

/**
 * Pruebas unitarias para CompanyServiceImplements siguiendo la metodología TDD.
 */
@ExtendWith(MockitoExtension.class)
class CompanyServiceImplementsTest {

    @InjectMocks
    private CompanyServiceImplements service;

    @Mock
    private CompanyRepository repository;

    @Spy
    private ProductionMapper productionMapper = new ProductionMapperImpl();

    private Company company;
    private CompanyDTO companyDTO;

    private static final Long COMPANY_ID = 1L;
    private static final String COMPANY_NAME = "Warner Bros";
    private static final String NEW_COMPANY_NAME = "Disney";

    @BeforeEach
    void setUp() {
        company = new Company();
        company.setId(COMPANY_ID);
        company.setName(COMPANY_NAME);

        companyDTO = new CompanyDTO(COMPANY_ID, COMPANY_NAME);
    }

    @Test
    void testGetCompanyById_Success() {
        // Given
        when(repository.findById(COMPANY_ID)).thenReturn(Optional.of(company));

        // When
        CompanyDTO result = service.getCompanyById(COMPANY_ID);

        // Then
        assertNotNull(result);
        assertEquals(COMPANY_ID, result.id());
        assertEquals(COMPANY_NAME, result.name());
    }

    @Test
    void testGetCompanyById_NotFound() {
        // Given
        when(repository.findById(COMPANY_ID)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(NotFoundCompanyException.class, () -> service.getCompanyById(COMPANY_ID));
    }

    @Test
    void testGetAllCompanies() {
        // Given
        when(repository.findAll()).thenReturn(Collections.singletonList(company));

        // When
        List<CompanyDTO> results = service.getAllCompanies();

        // Then
        assertNotNull(results);
        assertEquals(1, results.size());
        assertEquals(COMPANY_NAME, results.get(0).name());
    }

    @Test
    void testCreateCompany_Success() {
        // Given
        CompanyDTO inputDTO = new CompanyDTO(null, COMPANY_NAME);
        when(repository.existsByName(COMPANY_NAME)).thenReturn(false);
        when(repository.save(any(Company.class))).thenReturn(company);

        // When
        CompanyDTO result = service.createCompany(inputDTO);

        // Then
        assertNotNull(result);
        assertEquals(COMPANY_ID, result.id());
        assertEquals(COMPANY_NAME, result.name());
        verify(repository).existsByName(COMPANY_NAME);
        verify(repository).save(any(Company.class));
    }

    @Test
    void testCreateCompany_DuplicateName() {
        // Given
        CompanyDTO inputDTO = new CompanyDTO(null, COMPANY_NAME);
        when(repository.existsByName(COMPANY_NAME)).thenReturn(true);

        // When & Then
        assertThrows(DuplicateCompanyException.class, () -> service.createCompany(inputDTO));
        verify(repository, never()).save(any());
    }

    @Test
    void testUpdateCompany_Success() {
        // Given
        CompanyDTO updateDTO = new CompanyDTO(COMPANY_ID, NEW_COMPANY_NAME);
        when(repository.findById(COMPANY_ID)).thenReturn(Optional.of(company));
        when(repository.existsByName(NEW_COMPANY_NAME)).thenReturn(false);
        
        Company updatedEntity = new Company();
        updatedEntity.setId(COMPANY_ID);
        updatedEntity.setName(NEW_COMPANY_NAME);
        when(repository.save(any(Company.class))).thenReturn(updatedEntity);

        // When
        CompanyDTO result = service.updateCompany(COMPANY_ID, updateDTO);

        // Then
        assertNotNull(result);
        assertEquals(NEW_COMPANY_NAME, result.name());
        verify(repository).save(any(Company.class));
    }

    @Test
    void testUpdateCompany_NotFound() {
        // Given
        CompanyDTO updateDTO = new CompanyDTO(COMPANY_ID, NEW_COMPANY_NAME);
        when(repository.findById(COMPANY_ID)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(NotFoundCompanyException.class, () -> service.updateCompany(COMPANY_ID, updateDTO));
    }

    @Test
    void testUpdateCompany_DuplicateName() {
        // Given
        CompanyDTO updateDTO = new CompanyDTO(COMPANY_ID, NEW_COMPANY_NAME);
        when(repository.findById(COMPANY_ID)).thenReturn(Optional.of(company));
        when(repository.existsByName(NEW_COMPANY_NAME)).thenReturn(true);

        // When & Then
        assertThrows(DuplicateCompanyException.class, () -> service.updateCompany(COMPANY_ID, updateDTO));
    }

    @Test
    void testDeleteCompany_Success() {
        // Given
        when(repository.existsById(COMPANY_ID)).thenReturn(true);

        // When
        service.deleteCompany(COMPANY_ID);

        // Then
        verify(repository).deleteById(COMPANY_ID);
    }

    @Test
    void testDeleteCompany_NotFound() {
        // Given
        when(repository.existsById(COMPANY_ID)).thenReturn(false);

        // When & Then
        assertThrows(NotFoundCompanyException.class, () -> service.deleteCompany(COMPANY_ID));
    }
}
