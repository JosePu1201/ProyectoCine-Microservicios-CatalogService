package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.catalogController;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.StatusDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.CatalogExceptionHandler;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService.StatusService;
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
public class StatusControllerTest {

    private MockMvc mockMvc;

    @Mock
    private StatusService service;

    private ObjectMapper objectMapper = new ObjectMapper();

    private StatusDTO responseDto;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new StatusController(service))
                .setControllerAdvice(new CatalogExceptionHandler())
                .setMessageConverters(new org.springframework.http.converter.json.MappingJackson2HttpMessageConverter())
                .build();

        responseDto = new StatusDTO(1L, "Released");
    }

    @Test
    void getAllStatuses_ShouldReturnList() throws Exception {
        when(service.getAllStatuses()).thenReturn(List.of(responseDto));

        mockMvc.perform(get("/v1/status"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Released"));
    }

    @Test
    void getStatusById_ShouldReturnDto() throws Exception {
        when(service.getStatusById(1L)).thenReturn(responseDto);

        mockMvc.perform(get("/v1/status/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Released"));
    }

    @Test
    void createStatus_ShouldReturnCreated() throws Exception {
        StatusDTO req = new StatusDTO(null, "Released");
        when(service.createStatus(any(StatusDTO.class))).thenReturn(responseDto);

        mockMvc.perform(post("/v1/status")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Released"));
    }

    @Test
    void updateStatus_ShouldReturnOk() throws Exception {
        StatusDTO req = new StatusDTO(1L, "Updated Status");
        StatusDTO updatedResponse = new StatusDTO(1L, "Updated Status");
        when(service.updateStatus(eq(1L), any(StatusDTO.class))).thenReturn(updatedResponse);

        mockMvc.perform(put("/v1/status/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Updated Status"));
    }

    @Test
    void deleteStatus_ShouldReturnNoContent() throws Exception {
        doNothing().when(service).deleteStatus(1L);

        mockMvc.perform(delete("/v1/status/1"))
                .andExpect(status().isNoContent());
    }
}
