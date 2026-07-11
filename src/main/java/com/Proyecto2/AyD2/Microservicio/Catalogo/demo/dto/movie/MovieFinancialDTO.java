package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * DTO para datos financieros de la película.
 */
public record MovieFinancialDTO(
    Long id,
    @NotNull
    BigDecimal budget,
    @NotNull
    BigDecimal revenue
) {}
