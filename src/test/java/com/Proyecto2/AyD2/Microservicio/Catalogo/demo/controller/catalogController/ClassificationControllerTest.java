package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.catalogController;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.ClassificationDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.CatalogExceptionHandler;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService.ClassificationService;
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
public class ClassificationControllerTest {

    private MockMvc mockMvc;

    @Mock
    private ClassificationService service;

    private ObjectMapper objectMapper = new ObjectMapper();

    private ClassificationDTO responseDto;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new ClassificationController(service))
                .setControllerAdvice(new CatalogExceptionHandler())
                .setMessageConverters(new org.springframework.http.converter.json.MappingJackson2HttpMessageConverter())
                .build();

        responseDto = new ClassificationDTO(1L, "PG-13", "Parents Strongly Cautioned");
    }

    @Test
    void getAllClassifications_ShouldReturnList() throws Exception {
        when(service.getAllClassifications()).thenReturn(List.of(responseDto));

        mockMvc.perform(get("/v1/classifications"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].code").value("PG-13"));
    }

    @Test
    void getClassificationById_ShouldReturnDto() throws Exception {
        when(service.getClassificationById(1L)).thenReturn(responseDto);

        mockMvc.perform(get("/v1/classifications/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.code").value("PG-13"));
    }

    @Test
    void createClassification_ShouldReturnCreated() throws Exception {
        ClassificationDTO req = new ClassificationDTO(null, "PG-13", "Parents Strongly Cautioned");
        when(service.createClassification(any(ClassificationDTO.class))).thenReturn(responseDto);

        mockMvc.perform(post("/v1/classifications")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.code").value("PG-13"));
    }

    @Test
    void updateClassification_ShouldReturnOk() throws Exception {
        ClassificationDTO req = new ClassificationDTO(1L, "PG-13", "Updated Description");
        ClassificationDTO updatedResponse = new ClassificationDTO(1L, "PG-13", "Updated Description");
        when(service.updateClassification(eq(1L), any(ClassificationDTO.class))).thenReturn(updatedResponse);

        mockMvc.perform(put("/v1/classifications/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.description").value("Updated Description"));
    }

    @Test
    void deleteClassification_ShouldReturnNoContent() throws Exception {
        doNothing().when(service).deleteClassification(1L);

        mockMvc.perform(delete("/v1/classifications/1"))
                .andExpect(status().isNoContent());
    }
}
