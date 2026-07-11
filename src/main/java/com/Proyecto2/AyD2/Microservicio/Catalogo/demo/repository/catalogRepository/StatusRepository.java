package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Status;

/**
 * Repositorio para la gestión de estados de películas.
 */
@Repository
public interface StatusRepository extends JpaRepository<Status, Long> {
    boolean existsByName(String name);
}
