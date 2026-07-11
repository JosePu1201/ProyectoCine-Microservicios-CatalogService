package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.productionController;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.production.CompanyDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.CatalogExceptionHandler;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.productionService.CompanyService;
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
public class CompanyControllerTest {

    private MockMvc mockMvc;

    @Mock
    private CompanyService service;

    private ObjectMapper objectMapper = new ObjectMapper();

    private CompanyDTO responseDto;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new CompanyController(service))
                .setControllerAdvice(new CatalogExceptionHandler())
                .setMessageConverters(new org.springframework.http.converter.json.MappingJackson2HttpMessageConverter())
                .build();

        responseDto = new CompanyDTO(1L, "Warner Bros.");
    }

    @Test
    void getAllCompanies_ShouldReturnList() throws Exception {
        when(service.getAllCompanies()).thenReturn(List.of(responseDto));

        mockMvc.perform(get("/v1/companies"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Warner Bros."));
    }

    @Test
    void getCompanyById_ShouldReturnDto() throws Exception {
        when(service.getCompanyById(1L)).thenReturn(responseDto);

        mockMvc.perform(get("/v1/companies/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Warner Bros."));
    }

    @Test
    void createCompany_ShouldReturnCreated() throws Exception {
        CompanyDTO req = new CompanyDTO(null, "Warner Bros.");
        when(service.createCompany(any(CompanyDTO.class))).thenReturn(responseDto);

        mockMvc.perform(post("/v1/companies")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Warner Bros."));
    }

    @Test
    void updateCompany_ShouldReturnOk() throws Exception {
        CompanyDTO req = new CompanyDTO(1L, "Updated Warner Bros.");
        CompanyDTO updatedResponse = new CompanyDTO(1L, "Updated Warner Bros.");
        when(service.updateCompany(eq(1L), any(CompanyDTO.class))).thenReturn(updatedResponse);

        mockMvc.perform(put("/v1/companies/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Updated Warner Bros."));
    }

    @Test
    void deleteCompany_ShouldReturnNoContent() throws Exception {
        doNothing().when(service).deleteCompany(1L);

        mockMvc.perform(delete("/v1/companies/1"))
                .andExpect(status().isNoContent());
    }
}
