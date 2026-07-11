package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.RelationType;

@Repository
public interface RelationTypeRepository extends JpaRepository<RelationType, Long> {
    boolean existsByNameIgnoreCase(String name);
}
