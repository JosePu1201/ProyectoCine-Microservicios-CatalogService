package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.catalogController;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.ClassificationDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService.ClassificationService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Controlador REST para la gestión de Clasificaciones.
 */
@RestController
@RequestMapping("/v1/classifications")
@RequiredArgsConstructor
@Tag(name = "Catálogo: Clasificaciones", description = "Endpoints para la gestión de clasificaciones de películas (ej. G, PG, R)")
public class ClassificationController {

    private final ClassificationService classificationService;

    @GetMapping
    @Operation(summary = "Listar todas las clasificaciones", description = "Retorna una lista completa de todas las clasificaciones registradas.")
    public ResponseEntity<List<ClassificationDTO>> getAllClassifications() {
        return ResponseEntity.ok(classificationService.getAllClassifications());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener una clasificación por ID", description = "Retorna los detalles de una clasificación específica.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Clasificación encontrada"),
            @ApiResponse(responseCode = "404", description = "Clasificación no encontrada")
    })
    public ResponseEntity<ClassificationDTO> getClassificationById(@PathVariable Long id) {
        return ResponseEntity.ok(classificationService.getClassificationById(id));
    }

    @PostMapping
    @Operation(summary = "Crear una nueva clasificación", description = "Registra una nueva clasificación en el sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Clasificación creada"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos o duplicados")
    })
    public ResponseEntity<ClassificationDTO> createClassification(@Valid @RequestBody ClassificationDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(classificationService.createClassification(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar una clasificación", description = "Modifica los datos de una clasificación existente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Clasificación actualizada"),
            @ApiResponse(responseCode = "404", description = "Clasificación no encontrada"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    public ResponseEntity<ClassificationDTO> updateClassification(@PathVariable Long id,
            @Valid @RequestBody ClassificationDTO dto) {
        return ResponseEntity.ok(classificationService.updateClassification(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una clasificación", description = "Elimina de forma permanente una clasificación del sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Clasificación eliminada"),
            @ApiResponse(responseCode = "404", description = "Clasificación no encontrada")
    })
    public ResponseEntity<Void> deleteClassification(@PathVariable Long id) {
        classificationService.deleteClassification(id);
        return ResponseEntity.noContent().build();
    }
}
