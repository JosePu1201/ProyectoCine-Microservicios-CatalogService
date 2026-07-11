package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.catalogController;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.CompanyRoleDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.CatalogExceptionHandler;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService.CompanyRoleService;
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
public class CompanyRoleControllerTest {

    private MockMvc mockMvc;

    @Mock
    private CompanyRoleService service;

    private ObjectMapper objectMapper = new ObjectMapper();

    private CompanyRoleDTO responseDto;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new CompanyRoleController(service))
                .setControllerAdvice(new CatalogExceptionHandler())
                .setMessageConverters(new org.springframework.http.converter.json.MappingJackson2HttpMessageConverter())
                .build();

        responseDto = new CompanyRoleDTO(1L, "Production Company");
    }

    @Test
    void getAllCompanyRoles_ShouldReturnList() throws Exception {
        when(service.getAllCompanyRoles()).thenReturn(List.of(responseDto));

        mockMvc.perform(get("/v1/company-roles"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Production Company"));
    }

    @Test
    void getCompanyRoleById_ShouldReturnDto() throws Exception {
        when(service.getCompanyRoleById(1L)).thenReturn(responseDto);

        mockMvc.perform(get("/v1/company-roles/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Production Company"));
    }

    @Test
    void createCompanyRole_ShouldReturnCreated() throws Exception {
        CompanyRoleDTO req = new CompanyRoleDTO(null, "Production Company");
        when(service.createCompanyRole(any(CompanyRoleDTO.class))).thenReturn(responseDto);

        mockMvc.perform(post("/v1/company-roles")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Production Company"));
    }

    @Test
    void updateCompanyRole_ShouldReturnOk() throws Exception {
        CompanyRoleDTO req = new CompanyRoleDTO(1L, "Updated Role");
        CompanyRoleDTO updatedResponse = new CompanyRoleDTO(1L, "Updated Role");
        when(service.updateCompanyRole(eq(1L), any(CompanyRoleDTO.class))).thenReturn(updatedResponse);

        mockMvc.perform(put("/v1/company-roles/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Updated Role"));
    }

    @Test
    void deleteCompanyRole_ShouldReturnNoContent() throws Exception {
        doNothing().when(service).deleteCompanyRole(1L);

        mockMvc.perform(delete("/v1/company-roles/1"))
                .andExpect(status().isNoContent());
    }
}
