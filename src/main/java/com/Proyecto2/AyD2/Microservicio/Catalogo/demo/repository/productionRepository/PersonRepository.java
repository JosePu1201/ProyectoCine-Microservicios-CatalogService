package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.productionRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.production.Person;


@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {
    List<Person> findByFullNameContainingIgnoreCase(String fullName);
    boolean existsByFullName(String fullName);
}
