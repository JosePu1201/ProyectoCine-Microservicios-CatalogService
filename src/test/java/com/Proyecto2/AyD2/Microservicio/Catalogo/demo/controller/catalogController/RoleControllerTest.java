package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.catalogController;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.RoleDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.CatalogExceptionHandler;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService.RoleService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
public class RoleControllerTest {

    private MockMvc mockMvc;

    @Mock
    private RoleService service;

    private ObjectMapper objectMapper = new ObjectMapper();

    private RoleDTO responseDto;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new RoleController(service))
                .setControllerAdvice(new CatalogExceptionHandler())
                .setMessageConverters(new org.springframework.http.converter.json.MappingJackson2HttpMessageConverter())
                .build();

        responseDto = new RoleDTO(1L, "Actor");
    }

    @Test
    void getAllRoles_ShouldReturnList() throws Exception {
        when(service.getAllRoles()).thenReturn(List.of(responseDto));

        mockMvc.perform(get("/v1/roles"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Actor"));
    }

    @Test
    void getRoleById_ShouldReturnDto() throws Exception {
        when(service.getRoleById(1L)).thenReturn(responseDto);

        mockMvc.perform(get("/v1/roles/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Actor"));
    }

    @Test
    void createRole_ShouldReturnCreated() throws Exception {
        RoleDTO req = new RoleDTO(null, "Actor");
        when(service.createRole(any(RoleDTO.class))).thenReturn(responseDto);

        mockMvc.perform(post("/v1/roles")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Actor"));
    }

    @Test
    void updateRole_ShouldReturnOk() throws Exception {
        RoleDTO req = new RoleDTO(1L, "Updated Role");
        RoleDTO updatedResponse = new RoleDTO(1L, "Updated Role");
        when(service.updateRole(eq(1L), any(RoleDTO.class))).thenReturn(updatedResponse);

        mockMvc.perform(put("/v1/roles/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Updated Role"));
    }

    @Test
    void deleteRole_ShouldReturnNoContent() throws Exception {
        doNothing().when(service).deleteRole(1L);

        mockMvc.perform(delete("/v1/roles/1"))
                .andExpect(status().isNoContent());
    }
}
