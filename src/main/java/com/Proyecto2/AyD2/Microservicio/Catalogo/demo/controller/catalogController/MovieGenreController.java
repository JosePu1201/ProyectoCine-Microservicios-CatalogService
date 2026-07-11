package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.catalogController;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.MovieGenreDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService.MovieGenreService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Controlador REST para la gestión de relaciones entre Películas y Géneros.
 */
@RestController
@RequestMapping("/v1/movie-genres")
@RequiredArgsConstructor
@Tag(name = "Catálogo: Géneros de Películas", description = "Endpoints para la gestión de relaciones entre películas y géneros")
public class MovieGenreController {

    private final MovieGenreService movieGenreService;

    @GetMapping("/movie/{movieId}")
    @Operation(summary = "Obtener géneros por ID de película", description = "Retorna los géneros asociados a una película.")
    public ResponseEntity<List<MovieGenreDTO>> getGenresByMovieId(@PathVariable Long movieId) {
        return ResponseEntity.ok(movieGenreService.getGenresByMovieId(movieId));
    }

    @PostMapping
    @Operation(summary = "Agregar un género a una película", description = "Crea una relación entre una película y un género.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Relación creada"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    public ResponseEntity<MovieGenreDTO> addGenreToMovie(@Valid @RequestBody MovieGenreDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(movieGenreService.addGenreToMovie(dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un género de una película", description = "Elimina la relación por ID de relación.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Relación eliminada"),
            @ApiResponse(responseCode = "404", description = "Relación no encontrada")
    })
    public ResponseEntity<Void> removeGenreFromMovie(@PathVariable Long id) {
        movieGenreService.removeGenreFromMovie(id);
        return ResponseEntity.noContent().build();
    }
}
