package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.CountryDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.DuplicateCountryException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.NotFoundCountryException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.catalog.CatalogMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Country;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.CountryRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementación de CountryService para la gestión de países.
 */
@Service
@RequiredArgsConstructor
public class CountryServiceImplements implements CountryService {
    private final CountryRepository repository;
    private final CatalogMapper catalogMapper;

    @Override
    @Transactional
    public CountryDTO getCountryById(Long id) {
        Country country = repository.findById(id)
                .orElseThrow(() -> new NotFoundCountryException("Country not found"));
        return catalogMapper.toCountryDTO(country);
    }
    @Override
    @Transactional
    public List<CountryDTO> getAllCountries() {
        return repository.findAll().stream()
                .map(catalogMapper::toCountryDTO)
                .collect(Collectors.toList());
    }

    
    @Override
    @Transactional
    public CountryDTO createCountry(CountryDTO dto) {
        if (repository.existsByNameIgnoreCase(dto.name())) {
            throw new DuplicateCountryException("Country name already exists");
        }
        Country country = catalogMapper.toCountry(dto);
        Country saved = repository.save(country);
        return catalogMapper.toCountryDTO(saved);
    }

    @Override
    @Transactional
    public CountryDTO updateCountry(Long id, CountryDTO dto) {
        Country country = repository.findById(id)
                .orElseThrow(() -> new NotFoundCountryException("Country not found"));
        country.setName(dto.name());
        Country updated = repository.save(country);
        return catalogMapper.toCountryDTO(updated);
    }

    @Override
    @Transactional
    public void deleteCountry(Long id) {
        if (!repository.existsById(id)) {
            throw new NotFoundCountryException("Country not found");
        }
        repository.deleteById(id);
    }
}
