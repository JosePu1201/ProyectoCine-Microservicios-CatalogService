package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * DTO para el estado de la película.
 */
public record StatusDTO(
	Long id,
	@NotNull
	@Size(max = 50)
	String name
) {}
