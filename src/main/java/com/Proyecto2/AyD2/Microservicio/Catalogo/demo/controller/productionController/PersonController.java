package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.productionController;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.production.PersonDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.productionService.PersonService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Controlador REST para la gestión de Personas.
 */
@RestController
@RequestMapping("/v1/persons")
@RequiredArgsConstructor
@Tag(name = "Producción: Personas", description = "Endpoints para la gestión de personas en producción (actores, directores, etc.)")
public class PersonController {

    private final PersonService personService;

    @GetMapping
    @Operation(summary = "Listar todas las personas", description = "Retorna una lista completa de todas las personas registradas.")
    public ResponseEntity<List<PersonDTO>> getAllPersons() {
        return ResponseEntity.ok(personService.getAllPersons());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener una persona por ID", description = "Retorna los detalles de una persona específica.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Persona encontrada"),
            @ApiResponse(responseCode = "404", description = "Persona no encontrada")
    })
    public ResponseEntity<PersonDTO> getPersonById(@PathVariable Long id) {
        return ResponseEntity.ok(personService.getPersonById(id));
    }

    @PostMapping
    @Operation(summary = "Crear una nueva persona", description = "Registra una nueva persona en el sistema.")
    public ResponseEntity<PersonDTO> createPerson(@Valid @RequestBody PersonDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(personService.createPerson(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar una persona", description = "Modifica los datos de una persona existente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Persona actualizada"),
            @ApiResponse(responseCode = "404", description = "Persona no encontrada")
    })
    public ResponseEntity<PersonDTO> updatePerson(@PathVariable Long id, @Valid @RequestBody PersonDTO dto) {
        return ResponseEntity.ok(personService.updatePerson(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una persona", description = "Elimina de forma permanente una persona del sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Persona eliminada"),
            @ApiResponse(responseCode = "404", description = "Persona no encontrada")
    })
    public ResponseEntity<Void> deletePerson(@PathVariable Long id) {
        personService.deletePerson(id);
        return ResponseEntity.noContent().build();
    }
}
