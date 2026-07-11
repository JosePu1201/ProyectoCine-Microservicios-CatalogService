package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.productionService;

import java.util.List;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.production.PersonDTO;

/**
 * Interfaz para el servicio de gestión de personas (actores, directores, etc.).
 */
public interface PersonService {
    /**
     * Obtiene una persona por su ID.
     */
    PersonDTO getPersonById(Long id);

    /**
     * Obtiene todas las personas.
     */
    List<PersonDTO> getAllPersons();

    /**
     * Crea una nueva persona.
     */
    PersonDTO createPerson(PersonDTO dto);

    /**
     * Actualiza una persona existente.
     */
    PersonDTO updatePerson(Long id, PersonDTO dto);

    /**
     * Elimina una persona.
     */
    void deletePerson(Long id);
}
