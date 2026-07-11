package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.catalogController;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.CompanyRoleDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService.CompanyRoleService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Controlador REST para la gestión de Roles de Empresa.
 */
@RestController
@RequestMapping("/v1/company-roles")
@RequiredArgsConstructor
@Tag(name = "Catálogo: Roles de Empresa", description = "Endpoints para la gestión de roles de empresas")
public class CompanyRoleController {

    private final CompanyRoleService companyRoleService;

    @GetMapping
    @Operation(summary = "Listar todos los roles de empresa", description = "Retorna una lista completa de todos los roles de empresa registrados.")
    public ResponseEntity<List<CompanyRoleDTO>> getAllCompanyRoles() {
        return ResponseEntity.ok(companyRoleService.getAllCompanyRoles());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un rol de empresa por ID", description = "Retorna los detalles de un rol de empresa específico.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Rol de empresa encontrado"),
            @ApiResponse(responseCode = "404", description = "Rol de empresa no encontrado")
    })
    public ResponseEntity<CompanyRoleDTO> getCompanyRoleById(@PathVariable Long id) {
        return ResponseEntity.ok(companyRoleService.getCompanyRoleById(id));
    }

    @PostMapping
    @Operation(summary = "Crear un nuevo rol de empresa", description = "Registra un nuevo rol de empresa en el sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Rol de empresa creado"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    public ResponseEntity<CompanyRoleDTO> createCompanyRole(@Valid @RequestBody CompanyRoleDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(companyRoleService.createCompanyRole(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un rol de empresa", description = "Modifica los datos de un rol de empresa existente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Rol de empresa actualizado"),
            @ApiResponse(responseCode = "404", description = "Rol de empresa no encontrado"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    public ResponseEntity<CompanyRoleDTO> updateCompanyRole(@PathVariable Long id,
            @Valid @RequestBody CompanyRoleDTO dto) {
        return ResponseEntity.ok(companyRoleService.updateCompanyRole(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un rol de empresa", description = "Elimina de forma permanente un rol de empresa del sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Rol de empresa eliminado"),
            @ApiResponse(responseCode = "404", description = "Rol de empresa no encontrado")
    })
    public ResponseEntity<Void> deleteCompanyRole(@PathVariable Long id) {
        companyRoleService.deleteCompanyRole(id);
        return ResponseEntity.noContent().build();
    }
}
