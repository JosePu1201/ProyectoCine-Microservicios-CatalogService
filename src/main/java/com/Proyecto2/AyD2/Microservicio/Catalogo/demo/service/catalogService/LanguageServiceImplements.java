package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.LanguageDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.DuplicateLanguageException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.NotFoundLanguageException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.catalog.CatalogMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Language;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.LanguageRepository;

import lombok.RequiredArgsConstructor;

/**
 * Implementación de LanguageService para la gestión de idiomas.
 */
@Service
@RequiredArgsConstructor
public class LanguageServiceImplements implements LanguageService {
    private final LanguageRepository repository;
    private final CatalogMapper catalogMapper;

    @Override
    @Transactional(readOnly = true)
    public LanguageDTO getLanguageById(Long id) {
        Language language = repository.findById(id)
                .orElseThrow(() -> new NotFoundLanguageException("Language not found with id: " + id));
        return catalogMapper.toLanguageDTO(language);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public List<LanguageDTO> getAllLanguages() {
        return repository.findAll().stream()
                .map(catalogMapper::toLanguageDTO)
                .collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public LanguageDTO createLanguage(LanguageDTO dto) {
        if (repository.existsByNameIgnoreCase(dto.name())) {
            throw new DuplicateLanguageException("Language name already exists: " + dto.name());
        }
        Language language = catalogMapper.toLanguage(dto);
        Language saved = repository.save(language);
        return catalogMapper.toLanguageDTO(saved);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public LanguageDTO updateLanguage(Long id, LanguageDTO dto) {
        Language existing = repository.findById(id)
                .orElseThrow(() -> new NotFoundLanguageException("Language not found with id: " + id));
        if (repository.existsByNameIgnoreCase(dto.name()) && !existing.getName().equalsIgnoreCase(dto.name())) {
            throw new DuplicateLanguageException("Language name already exists: " + dto.name());
        }
        existing.setName(dto.name());
        Language updated = repository.save(existing);
        return catalogMapper.toLanguageDTO(updated);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public void deleteLanguage(Long id) {
        Language existing = repository.findById(id)
                .orElseThrow(() -> new NotFoundLanguageException("Language not found with id: " + id));
        repository.delete(existing);
    }
}
