package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.catalogController;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.CountryDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService.CountryService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Controlador REST para la gestión de Países.
 */
@RestController
@RequestMapping("/v1/countries")
@RequiredArgsConstructor
@Tag(name = "Catálogo: Países", description = "Endpoints para la gestión de países")
public class CountryController {

    private final CountryService countryService;

    @GetMapping
    @Operation(summary = "Listar todos los países", description = "Retorna una lista completa de todos los países registrados.")
    public ResponseEntity<List<CountryDTO>> getAllCountries() {
        return ResponseEntity.ok(countryService.getAllCountries());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un país por ID", description = "Retorna los detalles de un país específico.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "País encontrado"),
            @ApiResponse(responseCode = "404", description = "País no encontrado")
    })
    public ResponseEntity<CountryDTO> getCountryById(@PathVariable Long id) {
        return ResponseEntity.ok(countryService.getCountryById(id));
    }

    @PostMapping
    @Operation(summary = "Crear un nuevo país", description = "Registra un nuevo país en el sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "País creado"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    public ResponseEntity<CountryDTO> createCountry(@Valid @RequestBody CountryDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(countryService.createCountry(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un país", description = "Modifica los datos de un país existente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "País actualizado"),
            @ApiResponse(responseCode = "404", description = "País no encontrado"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    public ResponseEntity<CountryDTO> updateCountry(@PathVariable Long id, @Valid @RequestBody CountryDTO dto) {
        return ResponseEntity.ok(countryService.updateCountry(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un país", description = "Elimina de forma permanente un país del sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "País eliminado"),
            @ApiResponse(responseCode = "404", description = "País no encontrado")
    })
    public ResponseEntity<Void> deleteCountry(@PathVariable Long id) {
        countryService.deleteCountry(id);
        return ResponseEntity.noContent().build();
    }
}
