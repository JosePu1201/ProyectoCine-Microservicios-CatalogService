package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.StatusDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.DiplicateStatusException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.NotFoundStatusException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.catalog.CatalogMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Status;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.StatusRepository;

import lombok.RequiredArgsConstructor;

/**
 * Implementación de StatusService para la gestión de estados.
 */
@Service
@RequiredArgsConstructor
public class StatusServiceImplements implements StatusService {
    private final StatusRepository repository;
    private final CatalogMapper catalogMapper;

    @Override
    @Transactional(readOnly = true)
    public StatusDTO getStatusById(Long id) {
        Status status = repository.findById(id)
                .orElseThrow(() -> new NotFoundStatusException("Status no encontrado"));
        return catalogMapper.toStatusDTO(status);
    }

    @Override
    @Transactional(readOnly = true)
    public List<StatusDTO> getAllStatuses() {
        return repository.findAll().stream()
                .map(catalogMapper::toStatusDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public StatusDTO createStatus(StatusDTO dto) {
        if (repository.existsByName(dto.name())) {
            throw new DiplicateStatusException("Status with name " + dto.name() + " already exists");
        }
        Status status = catalogMapper.toStatus(dto);
        Status saved = repository.save(status);
        return catalogMapper.toStatusDTO(saved);
    }

    @Override
    @Transactional
    public StatusDTO updateStatus(Long id, StatusDTO dto) {
        Status existing = repository.findById(id)
                .orElseThrow(() -> new NotFoundStatusException("Status not found"));
        if (repository.existsByName(dto.name()) && !existing.getName().equalsIgnoreCase(dto.name())) {
            throw new DiplicateStatusException("Status with name " + dto.name() + " already exists");
        }
        existing.setName(dto.name());
        Status updated = repository.save(existing);
        return catalogMapper.toStatusDTO(updated);
    }

    @Override
    @Transactional
    public void deleteStatus(Long id) {
        Status existing = repository.findById(id)
                .orElseThrow(() -> new NotFoundStatusException("Status no encontrado"));
        repository.delete(existing);
    }
}
