package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.catalogController;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.MovieLanguageDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService.MovieLanguageService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Controlador REST para la gestión de relaciones entre Películas e Idiomas.
 */
@RestController
@RequestMapping("/v1/movie-languages")
@RequiredArgsConstructor
@Tag(name = "Catálogo: Idiomas de Películas", description = "Endpoints para la gestión de relaciones entre películas e idiomas")
public class MovieLanguageController {

    private final MovieLanguageService movieLanguageService;

    @GetMapping("/movie/{movieId}")
    @Operation(summary = "Obtener idiomas por ID de película", description = "Retorna los idiomas asociados a una película.")
    public ResponseEntity<List<MovieLanguageDTO>> getLanguagesByMovieId(@PathVariable Long movieId) {
        return ResponseEntity.ok(movieLanguageService.getLanguagesByMovieId(movieId));
    }

    @PostMapping
    @Operation(summary = "Agregar un idioma a una película", description = "Crea una relación entre una película y un idioma.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Relación creada"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    public ResponseEntity<MovieLanguageDTO> addLanguageToMovie(@Valid @RequestBody MovieLanguageDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(movieLanguageService.addLanguageToMovie(dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un idioma de una película", description = "Elimina la relación por ID de relación.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Relación eliminada"),
            @ApiResponse(responseCode = "404", description = "Relación no encontrada")
    })
    public ResponseEntity<Void> removeLanguageFromMovie(@PathVariable Long id) {
        movieLanguageService.removeLanguageFromMovie(id);
        return ResponseEntity.noContent().build();
    }
}
