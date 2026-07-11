package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.catalogController;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.RelationTypeDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.CatalogExceptionHandler;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService.RelationTypeService;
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
public class RelationTypeControllerTest {

    private MockMvc mockMvc;

    @Mock
    private RelationTypeService service;

    private ObjectMapper objectMapper = new ObjectMapper();

    private RelationTypeDTO responseDto;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new RelationTypeController(service))
                .setControllerAdvice(new CatalogExceptionHandler())
                .setMessageConverters(new org.springframework.http.converter.json.MappingJackson2HttpMessageConverter())
                .build();

        responseDto = new RelationTypeDTO(1L, "Sequel");
    }

    @Test
    void getAllRelationTypes_ShouldReturnList() throws Exception {
        when(service.getAllRelationTypes()).thenReturn(List.of(responseDto));

        mockMvc.perform(get("/v1/relation-types"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Sequel"));
    }

    @Test
    void getRelationTypeById_ShouldReturnDto() throws Exception {
        when(service.getRelationTypeById(1L)).thenReturn(responseDto);

        mockMvc.perform(get("/v1/relation-types/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Sequel"));
    }

    @Test
    void createRelationType_ShouldReturnCreated() throws Exception {
        RelationTypeDTO req = new RelationTypeDTO(null, "Sequel");
        when(service.createRelationType(any(RelationTypeDTO.class))).thenReturn(responseDto);

        mockMvc.perform(post("/v1/relation-types")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Sequel"));
    }

    @Test
    void updateRelationType_ShouldReturnOk() throws Exception {
        RelationTypeDTO req = new RelationTypeDTO(1L, "Updated Relation Type");
        RelationTypeDTO updatedResponse = new RelationTypeDTO(1L, "Updated Relation Type");
        when(service.updateRelationType(eq(1L), any(RelationTypeDTO.class))).thenReturn(updatedResponse);

        mockMvc.perform(put("/v1/relation-types/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Updated Relation Type"));
    }

    @Test
    void deleteRelationType_ShouldReturnNoContent() throws Exception {
        doNothing().when(service).deleteRelationType(1L);

        mockMvc.perform(delete("/v1/relation-types/1"))
                .andExpect(status().isNoContent());
    }
}
