package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog;

import jakarta.validation.constraints.Size;

public record RoleDTO(
    Long id,
    @Size(max = 50, message = "El rol excede el tampaño máximo de 50 caracteres")
    String name
) {
}
