package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.GenreDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.DuplicateGenreException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.NotFoundGenreException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.catalog.CatalogMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Genre;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.GenreRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

/**
 * Implementación de GenreService para la gestión de géneros.
 */
@Service
@RequiredArgsConstructor
public class GenreServiceImplements implements GenreService {
    private final GenreRepository repository;
    private final CatalogMapper catalogMapper;

    @Override
    public GenreDTO getGenreById(Long id) {
        Genre genre = repository.findById(id)
                .orElseThrow(() -> new NotFoundGenreException("Genre not found"));
        return catalogMapper.toGenreDTO(genre);
    }

    @Override
    @Transactional
    public List<GenreDTO> getAllGenres() {
        return repository.findAll().stream()
                .map(catalogMapper::toGenreDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public GenreDTO createGenre(GenreDTO dto) {

        if (repository.existsByNameIgnoreCase(dto.name())) {
            throw new DuplicateGenreException("Genre name already exists");
        }
        Genre genre = catalogMapper.toGenre(dto);
        genre.setId(null);
        Genre saved = repository.save(genre);
        return catalogMapper.toGenreDTO(saved);
    }

    @Override
    @Transactional
    public GenreDTO updateGenre(Long id, GenreDTO dto) {
        Genre genre = repository.findById(id)
                .orElseThrow(() -> new NotFoundGenreException("Genre not found"));
        if (repository.existsByNameIgnoreCase(dto.name())) {
            throw new DuplicateGenreException("Genre name already exists");
        }
        genre.setName(dto.name());
        Genre updated = repository.save(genre);
        return catalogMapper.toGenreDTO(updated);
    }

    @Override
    @Transactional
    public void deleteGenre(Long id) {
        if (!repository.existsById(id)) {
            throw new NotFoundGenreException("Genre not found");
        }
        repository.deleteById(id);
    }
}
