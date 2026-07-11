package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie;

import java.util.List;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.ClassificationDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.GenreDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.LanguageDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.StatusDTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/**
 * DTO de respuesta para película, incluye catálogos resumidos.
 */

public record MovieResponseDTO(
        Long id,
        @NotNull @Size(max = 255) String title,
        @Size(max = 65535) String synopsis,
        // validar que durationMinutes sea positivo
        @Positive Integer durationMinutes,
        @Positive Integer releaseYear,
        List<GenreDTO> genres,
        List<LanguageDTO> languages,
        StatusDTO status,
        ClassificationDTO classification) {
}
