package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.catalogController;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.RelationTypeDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService.RelationTypeService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Controlador REST para la gestión de Tipos de Relación.
 */
@RestController
@RequestMapping("/v1/relation-types")
@RequiredArgsConstructor
@Tag(name = "Catálogo: Tipos de Relación", description = "Endpoints para la gestión de tipos de relación")
public class RelationTypeController {

    private final RelationTypeService relationTypeService;

    @GetMapping
    @Operation(summary = "Listar todos los tipos de relación", description = "Retorna una lista completa de todos los tipos de relación registrados.")
    public ResponseEntity<List<RelationTypeDTO>> getAllRelationTypes() {
        return ResponseEntity.ok(relationTypeService.getAllRelationTypes());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un tipo de relación por ID", description = "Retorna los detalles de un tipo de relación específico.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tipo de relación encontrado"),
            @ApiResponse(responseCode = "404", description = "Tipo de relación no encontrado")
    })
    public ResponseEntity<RelationTypeDTO> getRelationTypeById(@PathVariable Long id) {
        return ResponseEntity.ok(relationTypeService.getRelationTypeById(id));
    }

    @PostMapping
    @Operation(summary = "Crear un nuevo tipo de relación", description = "Registra un nuevo tipo de relación en el sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Tipo de relación creado"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    public ResponseEntity<RelationTypeDTO> createRelationType(@Valid @RequestBody RelationTypeDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(relationTypeService.createRelationType(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un tipo de relación", description = "Modifica los datos de un tipo de relación existente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tipo de relación actualizado"),
            @ApiResponse(responseCode = "404", description = "Tipo de relación no encontrado"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    public ResponseEntity<RelationTypeDTO> updateRelationType(@PathVariable Long id,
            @Valid @RequestBody RelationTypeDTO dto) {
        return ResponseEntity.ok(relationTypeService.updateRelationType(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un tipo de relación", description = "Elimina de forma permanente un tipo de relación del sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Tipo de relación eliminado"),
            @ApiResponse(responseCode = "404", description = "Tipo de relación no encontrado")
    })
    public ResponseEntity<Void> deleteRelationType(@PathVariable Long id) {
        relationTypeService.deleteRelationType(id);
        return ResponseEntity.noContent().build();
    }
}
