package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.production;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * DTO para persona en una película, incluye el nombre del personaje.
 */
public record MoviePersonDTO(
	Long id,
	@NotNull
	@Size(max = 255)
	String fullName,
	@Size(max = 255)
	String role,
	@Size(max = 255)
	String characterName
) {}
