package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.production;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * DTO para persona relacionada con la producción.
 */
public record PersonDTO(
		Long id,
		@NotNull @Size(max = 255) String fullName,
		LocalDate birthDate,
		String country) {
}
