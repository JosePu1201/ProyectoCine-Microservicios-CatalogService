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

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.GenreDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService.GenreService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Controlador REST para la gestión de Géneros.
 */
@RestController
@RequestMapping("/v1/genres")
@RequiredArgsConstructor
@Tag(name = "Catálogo: Géneros", description = "Endpoints para la gestión de géneros cinematográficos (ej. Acción, Comedia, Drama)")
public class GenreController {

    private final GenreService genreService;

    @GetMapping
    @Operation(summary = "Listar todos los géneros", description = "Retorna una lista completa de todos los géneros registrados.")
    public ResponseEntity<List<GenreDTO>> getAllGenres() {
        return ResponseEntity.ok(genreService.getAllGenres());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un género por ID", description = "Retorna los detalles de un género específico.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Género encontrado"),
            @ApiResponse(responseCode = "404", description = "Género no encontrado")
    })
    public ResponseEntity<GenreDTO> getGenreById(@PathVariable Long id) {
        return ResponseEntity.ok(genreService.getGenreById(id));
    }

    @PostMapping
    @Operation(summary = "Crear un nuevo género", description = "Registra un nuevo género en el sistema.")
    public ResponseEntity<GenreDTO> createGenre(@Valid @RequestBody GenreDTO dto) {
        System.out.println("GenreDTO: " + dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(genreService.createGenre(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un género", description = "Modifica los datos de un género existente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Género actualizado"),
            @ApiResponse(responseCode = "404", description = "Género no encontrado")
    })
    public ResponseEntity<GenreDTO> updateGenre(@PathVariable Long id, @Valid @RequestBody GenreDTO dto) {
        return ResponseEntity.ok(genreService.updateGenre(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un género", description = "Elimina de forma permanente un género del sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Género eliminado"),
            @ApiResponse(responseCode = "404", description = "Género no encontrado")
    })
    public ResponseEntity<Void> deleteGenre(@PathVariable Long id) {
        genreService.deleteGenre(id);
        return ResponseEntity.noContent().build();
    }
}
