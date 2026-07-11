package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Language;

@Repository
public interface LanguageRepository extends JpaRepository<Language, Long> {
    boolean existsByNameIgnoreCase(String name);
}
