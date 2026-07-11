package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * DTO para el idioma de la película.
 */
public record LanguageDTO(
	Long id,
	@NotNull
	@Size(max = 100)
	String name
) {}
