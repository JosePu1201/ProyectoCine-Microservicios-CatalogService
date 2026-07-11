package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.catalogController;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.StatusDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService.StatusService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Controlador REST para la gestión de Estados.
 */
@RestController
@RequestMapping("/v1/status")
@RequiredArgsConstructor
@Tag(name = "Catálogo: Estados", description = "Endpoints para la gestión de estados")
public class StatusController {

    private final StatusService statusService;

    @GetMapping
    @Operation(summary = "Listar todos los estados", description = "Retorna una lista completa de todos los estados registrados.")
    public ResponseEntity<List<StatusDTO>> getAllStatuses() {
        return ResponseEntity.ok(statusService.getAllStatuses());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un estado por ID", description = "Retorna los detalles de un estado específico.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Estado encontrado"),
            @ApiResponse(responseCode = "404", description = "Estado no encontrado")
    })
    public ResponseEntity<StatusDTO> getStatusById(@PathVariable Long id) {
        return ResponseEntity.ok(statusService.getStatusById(id));
    }

    @PostMapping
    @Operation(summary = "Crear un nuevo estado", description = "Registra un nuevo estado en el sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Estado creado"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    public ResponseEntity<StatusDTO> createStatus(@Valid @RequestBody StatusDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(statusService.createStatus(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un estado", description = "Modifica los datos de un estado existente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Estado actualizado"),
            @ApiResponse(responseCode = "404", description = "Estado no encontrado"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    public ResponseEntity<StatusDTO> updateStatus(@PathVariable Long id, @Valid @RequestBody StatusDTO dto) {
        return ResponseEntity.ok(statusService.updateStatus(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un estado", description = "Elimina de forma permanente un estado del sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Estado eliminado"),
            @ApiResponse(responseCode = "404", description = "Estado no encontrado")
    })
    public ResponseEntity<Void> deleteStatus(@PathVariable Long id) {
        statusService.deleteStatus(id);
        return ResponseEntity.noContent().build();
    }
}
