package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Classification;

@Repository
public interface ClassificationRepository extends JpaRepository<Classification, Long> {
    boolean existsByCode(String code);
}
