package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * DTO para la clasificación de la película.
 */
public record ClassificationDTO(

		Long id,
		@NotNull @Size(max = 10) String code,
		@Size(max = 255) String description) {
}
