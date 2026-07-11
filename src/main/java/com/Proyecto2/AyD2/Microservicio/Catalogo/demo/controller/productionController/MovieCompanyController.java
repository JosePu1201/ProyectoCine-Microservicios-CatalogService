package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.productionController;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.production.MovieCompanyDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.productionService.MovieCompanyService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

/**
 * Controlador REST para la gestión de relaciones entre Películas y Empresas.
 */
@RestController
@RequestMapping("/v1/movie-companies")
@RequiredArgsConstructor
@Tag(name = "Producción: Empresas de Películas", description = "Endpoints para la gestión de relaciones entre películas y empresas productoras")
public class MovieCompanyController {

    private final MovieCompanyService movieCompanyService;

    @GetMapping("/movie/{movieId}")
    @Operation(summary = "Obtener empresas por ID de película", description = "Retorna las empresas asociadas a una película.")
    public ResponseEntity<List<MovieCompanyDTO>> getCompaniesByMovieId(@PathVariable Long movieId) {
        return ResponseEntity.ok(movieCompanyService.getCompaniesByMovieId(movieId));
    }

    @PostMapping
    @Operation(summary = "Agregar una empresa a una película", description = "Crea una relación entre una película y una empresa.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Relación creada"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    public ResponseEntity<MovieCompanyDTO> addCompanyToMovie(
            @RequestParam Long movieId, 
            @RequestParam Long companyId, 
            @RequestParam Long companyRoleId) {
        return ResponseEntity.status(HttpStatus.CREATED).body(movieCompanyService.addCompanyToMovie(movieId, companyId, companyRoleId));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una empresa de una película", description = "Elimina la relación por ID de relación.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Relación eliminada"),
            @ApiResponse(responseCode = "404", description = "Relación no encontrada")
    })
    public ResponseEntity<Void> removeCompanyFromMovie(@PathVariable Long id) {
        movieCompanyService.removeCompanyFromMovie(id);
        return ResponseEntity.noContent().build();
    }
}
