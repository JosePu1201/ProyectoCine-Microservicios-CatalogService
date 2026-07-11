package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.movieController;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieFinancialDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieResponseDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.movieService.MovieService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Controlador REST para la gestión principal de Películas.
 */
@RestController
@RequestMapping("/v1/movies")
@RequiredArgsConstructor
@Tag(name = "Películas: Gestión Principal", description = "Endpoints para la gestión central de películas")
public class MovieController {

        private final MovieService movieService;

        @GetMapping
        @Operation(summary = "Listar todas las películas", description = "Retorna una lista completa de todas las películas.")
        public ResponseEntity<List<MovieResponseDTO>> getAllMovies() {
                return ResponseEntity.ok(movieService.getAllMovies());
        }

        @GetMapping("/full")
        @Operation(summary = "Listar todas las películas con relaciones", description = "Retorna una lista completa de todas las películas incluyendo todas sus relaciones (géneros, idiomas, actores, etc).")
        public ResponseEntity<List<com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieFullResponseDTO>> getAllMoviesFull() {
                return ResponseEntity.ok(movieService.getAllMoviesFull());
        }

        @GetMapping("/full/{id}")
        @Operation(summary = "Obtener una película por ID con relaciones", description = "Retorna los detalles de una película específica incluyendo todas sus relaciones (géneros, idiomas, actores, etc).")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "Película encontrada"),
                        @ApiResponse(responseCode = "404", description = "Película no encontrada")
        })
        public ResponseEntity<com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieFullResponseDTO> getMovieByIdFull(
                        @PathVariable Long id) {
                return ResponseEntity.ok(movieService.getMovieByIdFull(id));
        }

        @GetMapping("/{id}")
        @Operation(summary = "Obtener una película por ID", description = "Retorna los detalles de una película específica.")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "Película encontrada"),
                        @ApiResponse(responseCode = "404", description = "Película no encontrada")
        })
        public ResponseEntity<MovieResponseDTO> getMovieById(@PathVariable Long id) {
                return ResponseEntity.ok(movieService.getMovieById(id));
        }

        @PostMapping
        @Operation(summary = "Crear una nueva película", description = "Registra una nueva película en el sistema junto con sus datos financieros.")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "201", description = "Película creada"),
                        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
        })
        public ResponseEntity<MovieResponseDTO> createMovie(@Valid @RequestBody MovieCreateRequest request) {
                return ResponseEntity.status(HttpStatus.CREATED)
                                .body(movieService.createMovie(request.movie(), request.financials()));
        }

        @PutMapping("/{id}")
        @Operation(summary = "Actualizar una película", description = "Modifica los datos principales de una película existente.")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "Película actualizada"),
                        @ApiResponse(responseCode = "404", description = "Película no encontrada"),
                        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
        })
        public ResponseEntity<MovieResponseDTO> updateMovie(@PathVariable Long id,
                        @Valid @RequestBody MovieResponseDTO movieDto) {
                return ResponseEntity.ok(movieService.updateMovie(id, movieDto));
        }

        @DeleteMapping("/{id}")
        @Operation(summary = "Eliminar una película", description = "Elimina de forma permanente una película del sistema.")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "204", description = "Película eliminada"),
                        @ApiResponse(responseCode = "404", description = "Película no encontrada")
        })
        public ResponseEntity<Void> deleteMovie(@PathVariable Long id) {
                movieService.deleteMovie(id);
                return ResponseEntity.noContent().build();
        }

        /**
         * DTO envoltorio para la creación de una película y sus finanzas.
         */
        public record MovieCreateRequest(
                        @Valid MovieResponseDTO movie,
                        @Valid MovieFinancialDTO financials) {
        }
}
