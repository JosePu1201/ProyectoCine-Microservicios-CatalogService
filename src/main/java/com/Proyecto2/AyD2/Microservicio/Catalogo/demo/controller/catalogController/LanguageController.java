package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.catalogController;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.LanguageDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService.LanguageService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Controlador REST para la gestión de Idiomas.
 */
@RestController
@RequestMapping("/v1/languages")
@RequiredArgsConstructor
@Tag(name = "Catálogo: Idiomas", description = "Endpoints para la gestión de idiomas")
public class LanguageController {

    private final LanguageService languageService;

    @GetMapping
    @Operation(summary = "Listar todos los idiomas", description = "Retorna una lista completa de todos los idiomas registrados.")
    public ResponseEntity<List<LanguageDTO>> getAllLanguages() {
        return ResponseEntity.ok(languageService.getAllLanguages());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un idioma por ID", description = "Retorna los detalles de un idioma específico.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Idioma encontrado"),
            @ApiResponse(responseCode = "404", description = "Idioma no encontrado")
    })
    public ResponseEntity<LanguageDTO> getLanguageById(@PathVariable Long id) {
        return ResponseEntity.ok(languageService.getLanguageById(id));
    }

    @PostMapping
    @Operation(summary = "Crear un nuevo idioma", description = "Registra un nuevo idioma en el sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Idioma creado"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    public ResponseEntity<LanguageDTO> createLanguage(@Valid @RequestBody LanguageDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(languageService.createLanguage(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un idioma", description = "Modifica los datos de un idioma existente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Idioma actualizado"),
            @ApiResponse(responseCode = "404", description = "Idioma no encontrado"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    public ResponseEntity<LanguageDTO> updateLanguage(@PathVariable Long id, @Valid @RequestBody LanguageDTO dto) {
        return ResponseEntity.ok(languageService.updateLanguage(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un idioma", description = "Elimina de forma permanente un idioma del sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Idioma eliminado"),
            @ApiResponse(responseCode = "404", description = "Idioma no encontrado")
    })
    public ResponseEntity<Void> deleteLanguage(@PathVariable Long id) {
        languageService.deleteLanguage(id);
        return ResponseEntity.noContent().build();
    }
}
