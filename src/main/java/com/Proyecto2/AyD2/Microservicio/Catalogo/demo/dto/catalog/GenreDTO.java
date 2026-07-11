package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * DTO para el género de película.
 */
public record GenreDTO(

		Long id,
		@NotNull @Size(max = 100) String name) {
}
