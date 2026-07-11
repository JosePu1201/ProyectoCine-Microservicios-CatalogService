package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Define el rol que desempeña una compañía en una película (ej. Productora,
 * Distribuidora).
 */
@Entity
@Table(name = "company_role")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class CompanyRole {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;
}
