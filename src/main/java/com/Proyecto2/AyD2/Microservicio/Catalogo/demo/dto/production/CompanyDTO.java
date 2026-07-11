package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.production;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * DTO para compañía de producción.
 */
public record CompanyDTO(
	Long id,
	@NotNull
	@Size(max = 255)
	String name
) {}
