package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.movieController;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.PosterDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.movieService.PosterService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import lombok.RequiredArgsConstructor;

/**
 * Controlador REST para la gestión de Posters de Películas.
 */
@RestController
@RequestMapping("/v1/posters")
@RequiredArgsConstructor
@Tag(name = "Películas: Posters", description = "Endpoints para la gestión de imágenes/posters de películas")
public class PosterController {

    private final PosterService posterService;

    @GetMapping("/movie/{movieId}")
    @Operation(summary = "Obtener posters por ID de película", description = "Retorna los posters asociados a una película específica.")
    public ResponseEntity<List<PosterDTO>> getPostersByMovieId(@PathVariable Long movieId) {
        return ResponseEntity.ok(posterService.getPostersByMovieId(movieId));
    }

    @PostMapping(value = "/movie/{movieId}", consumes = { MediaType.MULTIPART_FORM_DATA_VALUE })
    @Operation(summary = "Agregar un poster a una película", description = "Sube y asocia un poster a una película.")
    public ResponseEntity<PosterDTO> addPosterToMovie(
            @PathVariable Long movieId,
            @Parameter(description = "Imagen del poster", content = @io.swagger.v3.oas.annotations.media.Content(mediaType = MediaType.MULTIPART_FORM_DATA_VALUE, schema = @Schema(type = "string", format = "binary"))) @RequestParam(required = false) MultipartFile file) {
        return ResponseEntity.status(HttpStatus.CREATED).body(posterService.addPosterToMovie(movieId, file));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un poster", description = "Elimina un poster del sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Poster eliminado"),
            @ApiResponse(responseCode = "404", description = "Poster no encontrado")
    })
    public ResponseEntity<Void> deletePoster(@PathVariable Long id) {
        posterService.deletePoster(id);
        return ResponseEntity.noContent().build();
    }
}
