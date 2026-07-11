package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.production;

import jakarta.validation.constraints.NotNull;

/**
 * DTO para la relación entre una película y una empresa (productora/distribuidora).
 * @param id Identificador de la relación.
 * @param companyName Nombre de la empresa.
 * @param companyRole Rol de la empresa (ej. Productora, Distribuidora).
 */
public record MovieCompanyDTO(
    Long id,
    @NotNull
    String companyName,
    @NotNull
    String companyRole
) {}
