package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog;

import jakarta.validation.constraints.Size;

public record CompanyRoleDTO(
    Long id,
    @Size(max = 100, message = "El nombre del rol de la compañía no puede exceder los 100 caracteres")
    String name
) {
    
}
