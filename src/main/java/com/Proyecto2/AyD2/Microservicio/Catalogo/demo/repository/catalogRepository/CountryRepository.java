package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Country;

import java.util.Optional;

@Repository
public interface CountryRepository extends JpaRepository<Country, Long> {
    boolean existsByNameIgnoreCase(String name);
    Optional<Country> findByNameIgnoreCase(String name);
}
