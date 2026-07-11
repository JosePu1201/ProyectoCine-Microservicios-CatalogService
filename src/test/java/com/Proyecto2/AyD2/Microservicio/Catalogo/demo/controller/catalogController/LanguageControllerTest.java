package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.catalogController;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.LanguageDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.CatalogExceptionHandler;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService.LanguageService;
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
public class LanguageControllerTest {

    private MockMvc mockMvc;

    @Mock
    private LanguageService service;

    private ObjectMapper objectMapper = new ObjectMapper();

    private LanguageDTO responseDto;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new LanguageController(service))
                .setControllerAdvice(new CatalogExceptionHandler())
                .setMessageConverters(new org.springframework.http.converter.json.MappingJackson2HttpMessageConverter())
                .build();

        responseDto = new LanguageDTO(1L, "Spanish");
    }

    @Test
    void getAllLanguages_ShouldReturnList() throws Exception {
        when(service.getAllLanguages()).thenReturn(List.of(responseDto));

        mockMvc.perform(get("/v1/languages"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Spanish"));
    }

    @Test
    void getLanguageById_ShouldReturnDto() throws Exception {
        when(service.getLanguageById(1L)).thenReturn(responseDto);

        mockMvc.perform(get("/v1/languages/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Spanish"));
    }

    @Test
    void createLanguage_ShouldReturnCreated() throws Exception {
        LanguageDTO req = new LanguageDTO(null, "Spanish");
        when(service.createLanguage(any(LanguageDTO.class))).thenReturn(responseDto);

        mockMvc.perform(post("/v1/languages")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Spanish"));
    }

    @Test
    void updateLanguage_ShouldReturnOk() throws Exception {
        LanguageDTO req = new LanguageDTO(1L, "Updated Language");
        LanguageDTO updatedResponse = new LanguageDTO(1L, "Updated Language");
        when(service.updateLanguage(eq(1L), any(LanguageDTO.class))).thenReturn(updatedResponse);

        mockMvc.perform(put("/v1/languages/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Updated Language"));
    }

    @Test
    void deleteLanguage_ShouldReturnNoContent() throws Exception {
        doNothing().when(service).deleteLanguage(1L);

        mockMvc.perform(delete("/v1/languages/1"))
                .andExpect(status().isNoContent());
    }
}
