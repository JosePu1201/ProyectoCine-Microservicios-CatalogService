package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.catalogController;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.MovieLanguageDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.CatalogExceptionHandler;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService.MovieLanguageService;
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
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
public class MovieLanguageControllerTest {

    private MockMvc mockMvc;

    @Mock
    private MovieLanguageService service;

    private ObjectMapper objectMapper = new ObjectMapper();

    private MovieLanguageDTO responseDto;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new MovieLanguageController(service))
                .setControllerAdvice(new CatalogExceptionHandler())
                .setMessageConverters(new org.springframework.http.converter.json.MappingJackson2HttpMessageConverter())
                .build();

        responseDto = new MovieLanguageDTO(1L, 100L, 3L);
    }

    @Test
    void getLanguagesByMovieId_ShouldReturnList() throws Exception {
        when(service.getLanguagesByMovieId(100L)).thenReturn(List.of(responseDto));

        mockMvc.perform(get("/v1/movie-languages/movie/100"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].movieId").value(100))
                .andExpect(jsonPath("$[0].languageId").value(3));
    }

    @Test
    void addLanguageToMovie_ShouldReturnCreated() throws Exception {
        MovieLanguageDTO req = new MovieLanguageDTO(null, 100L, 3L);
        when(service.addLanguageToMovie(any(MovieLanguageDTO.class))).thenReturn(responseDto);

        mockMvc.perform(post("/v1/movie-languages")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.movieId").value(100))
                .andExpect(jsonPath("$.languageId").value(3));
    }

    @Test
    void removeLanguageFromMovie_ShouldReturnNoContent() throws Exception {
        doNothing().when(service).removeLanguageFromMovie(1L);

        mockMvc.perform(delete("/v1/movie-languages/1"))
                .andExpect(status().isNoContent());
    }
}
