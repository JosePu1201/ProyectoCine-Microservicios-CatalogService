package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.movieController;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieRelationDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.movieService.MovieRelationService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Controlador REST para la gestión de Relaciones entre Películas.
 */
@RestController
@RequestMapping("/v1/movie-relations")
@RequiredArgsConstructor
@Tag(name = "Películas: Relaciones", description = "Endpoints para la gestión de relaciones entre películas")
public class MovieRelationController {

    private final MovieRelationService movieRelationService;

    @GetMapping("/movie/{movieId}")
    @Operation(summary = "Obtener relaciones por ID de película", description = "Retorna las películas relacionadas a una película específica.")
    public ResponseEntity<List<MovieRelationDTO>> getRelationsByMovieId(@PathVariable Long movieId) {
        return ResponseEntity.ok(movieRelationService.getRelationsByMovieId(movieId));
    }

    @PostMapping
    @Operation(summary = "Agregar una relación entre películas", description = "Crea una relación entre dos películas.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Relación creada"),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    public ResponseEntity<MovieRelationDTO> addRelation(@Valid @RequestBody MovieRelationDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(movieRelationService.addRelation(dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una relación", description = "Elimina de forma permanente una relación del sistema.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Relación eliminada"),
        @ApiResponse(responseCode = "404", description = "Relación no encontrada")
    })
    public ResponseEntity<Void> removeRelation(@PathVariable Long id) {
        movieRelationService.removeRelation(id);
        return ResponseEntity.noContent().build();
    }
}
