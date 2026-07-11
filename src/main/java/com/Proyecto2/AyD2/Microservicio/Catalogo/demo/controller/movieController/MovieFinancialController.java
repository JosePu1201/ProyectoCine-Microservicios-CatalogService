package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.movieController;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieFinancialDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.movieService.MovieFinancialService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Controlador REST para la gestión financiera de Películas.
 */
@RestController
@RequestMapping("/v1/movie-financials")
@RequiredArgsConstructor
@Tag(name = "Películas: Finanzas", description = "Endpoints para la gestión de datos financieros de películas")
public class MovieFinancialController {

    private final MovieFinancialService movieFinancialService;

    @GetMapping("/movie/{movieId}")
    @Operation(summary = "Obtener finanzas por ID de película", description = "Retorna los datos financieros asociados a una película.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Datos financieros encontrados"),
            @ApiResponse(responseCode = "404", description = "Película o datos no encontrados")
    })
    public ResponseEntity<MovieFinancialDTO> getFinancialsByMovieId(@PathVariable Long movieId) {
        return ResponseEntity.ok(movieFinancialService.getFinancialsByMovieId(movieId));
    }

    @PutMapping("/movie/{movieId}")
    @Operation(summary = "Actualizar finanzas de una película", description = "Modifica los datos financieros de una película existente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Datos financieros actualizados"),
            @ApiResponse(responseCode = "404", description = "Película o datos no encontrados"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    public ResponseEntity<MovieFinancialDTO> updateFinancials(@PathVariable Long movieId,
            @Valid @RequestBody MovieFinancialDTO dto) {
        return ResponseEntity.ok(movieFinancialService.updateFinancials(movieId, dto));
    }
}
