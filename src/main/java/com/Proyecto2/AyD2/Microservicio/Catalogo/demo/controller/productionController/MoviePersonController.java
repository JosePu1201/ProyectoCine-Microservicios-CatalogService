package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.productionController;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.production.MoviePersonDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.productionService.MoviePersonService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

/**
 * Controlador REST para la gestión de relaciones entre Películas y Personas.
 */
@RestController
@RequestMapping("/v1/movie-persons")
@RequiredArgsConstructor
@Tag(name = "Producción: Personal de Películas", description = "Endpoints para la gestión de relaciones entre películas y personal (actores, directores, etc.)")
public class MoviePersonController {

    private final MoviePersonService moviePersonService;

    @GetMapping("/movie/{movieId}")
    @Operation(summary = "Obtener personal por ID de película", description = "Retorna el personal asociado a una película.")
    public ResponseEntity<List<MoviePersonDTO>> getPersonsByMovieId(@PathVariable Long movieId) {
        return ResponseEntity.ok(moviePersonService.getPersonsByMovieId(movieId));
    }

    @PostMapping
    @Operation(summary = "Agregar una persona a una película", description = "Crea una relación entre una película y una persona.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Relación creada"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    public ResponseEntity<MoviePersonDTO> addPersonToMovie(
            @RequestParam Long movieId, 
            @RequestParam Long personId, 
            @RequestParam Long roleId, 
            @RequestParam(required = false) String characterName) {
        return ResponseEntity.status(HttpStatus.CREATED).body(moviePersonService.addPersonToMovie(movieId, personId, roleId, characterName));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una persona de una película", description = "Elimina la relación por ID de relación.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Relación eliminada"),
            @ApiResponse(responseCode = "404", description = "Relación no encontrada")
    })
    public ResponseEntity<Void> removePersonFromMovie(@PathVariable Long id) {
        moviePersonService.removePersonFromMovie(id);
        return ResponseEntity.noContent().build();
    }
}
