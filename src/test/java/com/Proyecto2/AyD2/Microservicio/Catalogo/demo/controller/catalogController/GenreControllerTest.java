package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.catalogController;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.GenreDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.CatalogExceptionHandler;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService.GenreService;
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
public class GenreControllerTest {

    private MockMvc mockMvc;

    @Mock
    private GenreService service;

    private ObjectMapper objectMapper = new ObjectMapper();

    private GenreDTO responseDto;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new GenreController(service))
                .setControllerAdvice(new CatalogExceptionHandler())
                .setMessageConverters(new org.springframework.http.converter.json.MappingJackson2HttpMessageConverter())
                .build();

        responseDto = new GenreDTO(1L, "Sci-Fi");
    }

    @Test
    void getAllGenres_ShouldReturnList() throws Exception {
        when(service.getAllGenres()).thenReturn(List.of(responseDto));

        mockMvc.perform(get("/v1/genres"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Sci-Fi"));
    }

    @Test
    void getGenreById_ShouldReturnDto() throws Exception {
        when(service.getGenreById(1L)).thenReturn(responseDto);

        mockMvc.perform(get("/v1/genres/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Sci-Fi"));
    }

    @Test
    void createGenre_ShouldReturnCreated() throws Exception {
        GenreDTO req = new GenreDTO(null, "Sci-Fi");
        when(service.createGenre(any(GenreDTO.class))).thenReturn(responseDto);

        mockMvc.perform(post("/v1/genres")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Sci-Fi"));
    }

    @Test
    void updateGenre_ShouldReturnOk() throws Exception {
        GenreDTO req = new GenreDTO(1L, "Updated Genre");
        GenreDTO updatedResponse = new GenreDTO(1L, "Updated Genre");
        when(service.updateGenre(eq(1L), any(GenreDTO.class))).thenReturn(updatedResponse);

        mockMvc.perform(put("/v1/genres/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Updated Genre"));
    }

    @Test
    void deleteGenre_ShouldReturnNoContent() throws Exception {
        doNothing().when(service).deleteGenre(1L);

        mockMvc.perform(delete("/v1/genres/1"))
                .andExpect(status().isNoContent());
    }
}
