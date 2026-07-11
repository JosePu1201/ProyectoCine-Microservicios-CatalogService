package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.productionService;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.production.PersonDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.production.DuplicatePersonException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.production.NotFoundPersonException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.production.ProductionMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Country;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.production.Person;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.CountryRepository;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.productionRepository.PersonRepository;

import lombok.RequiredArgsConstructor;

/**
 * Implementación del servicio PersonService.
 * Gestiona la información de personas (actores, directores, etc.).
 */
@Service
@RequiredArgsConstructor
public class PersonServiceImplements implements PersonService {

    private final PersonRepository personRepository;
    private final CountryRepository countryRepository;
    private final ProductionMapper productionMapper;

    @Override
    @Transactional(readOnly = true)
    public PersonDTO getPersonById(Long id) {
        return personRepository.findById(id)
                .map(productionMapper::toPersonDTO)
                .orElseThrow(() -> new NotFoundPersonException("Person not found with ID: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<PersonDTO> getAllPersons() {
        return personRepository.findAll().stream()
                .map(productionMapper::toPersonDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public PersonDTO createPerson(PersonDTO dto) {
        // VALIDACIÓN: Evitar nombres duplicados
        if (personRepository.existsByFullName(dto.fullName())) {
            throw new DuplicatePersonException("Person with name " + dto.fullName() + " already exists");
        }

        Person person = productionMapper.toPerson(dto);

        // VALIDACIÓN: Buscar país por nombre
        if (dto.country() != null && !dto.country().isBlank()) {
            Optional<Country> country = countryRepository.findByNameIgnoreCase(dto.country());
            if (country.isEmpty()) {
                Country country1 = new Country();
                country1.setName(dto.country());
                person.setCountry(countryRepository.save(country1));
            } else {
                person.setCountry(country.get());
            }
        }

        Person savedPerson = personRepository.save(person);
        return productionMapper.toPersonDTO(savedPerson);
    }

    @Override
    @Transactional
    public PersonDTO updatePerson(Long id, PersonDTO dto) {
        Person existingPerson = personRepository.findById(id)
                .orElseThrow(() -> new NotFoundPersonException("Person not found with ID: " + id));

        // VALIDACIÓN: Evitar colisión de nombres con otras personas
        if (personRepository.existsByFullName(dto.fullName())
                && !existingPerson.getFullName().equalsIgnoreCase(dto.fullName())) {
            throw new DuplicatePersonException("Person with name " + dto.fullName() + " already exists");
        }

        existingPerson.setFullName(dto.fullName());
        existingPerson.setBirthDate(dto.birthDate());

        // VALIDACIÓN: Buscar país por nombre
        if (dto.country() != null && !dto.country().isBlank()) {
            Country country = countryRepository.findByNameIgnoreCase(dto.country())
                    .orElseThrow(() -> new RuntimeException("Country not found: " + dto.country()));
            existingPerson.setCountry(country);
        }

        Person updatedPerson = personRepository.save(existingPerson);
        return productionMapper.toPersonDTO(updatedPerson);
    }

    @Override
    @Transactional
    public void deletePerson(Long id) {
        if (!personRepository.existsById(id)) {
            throw new NotFoundPersonException("Person not found with ID: " + id);
        }
        personRepository.deleteById(id);
    }
}
