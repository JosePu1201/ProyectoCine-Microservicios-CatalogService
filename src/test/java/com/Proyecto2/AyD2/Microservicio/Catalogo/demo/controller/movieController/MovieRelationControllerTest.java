package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.movieController;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieRelationDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.CatalogExceptionHandler;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.movieService.MovieRelationService;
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
public class MovieRelationControllerTest {

    private MockMvc mockMvc;

    @Mock
    private MovieRelationService service;

    private ObjectMapper objectMapper = new ObjectMapper();

    private MovieRelationDTO relationDto;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new MovieRelationController(service))
                .setControllerAdvice(new CatalogExceptionHandler())
                .setMessageConverters(new org.springframework.http.converter.json.MappingJackson2HttpMessageConverter())
                .build();

        relationDto = new MovieRelationDTO(1L, 100L, 101L, 2L);
    }

    @Test
    void getRelationsByMovieId_ShouldReturnList() throws Exception {
        when(service.getRelationsByMovieId(100L)).thenReturn(List.of(relationDto));

        mockMvc.perform(get("/v1/movie-relations/movie/100"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].movieId").value(100))
                .andExpect(jsonPath("$[0].relatedMovieId").value(101))
                .andExpect(jsonPath("$[0].relationTypeId").value(2));
    }

    @Test
    void addRelation_ShouldReturnCreated() throws Exception {
        MovieRelationDTO req = new MovieRelationDTO(null, 100L, 101L, 2L);
        when(service.addRelation(any(MovieRelationDTO.class))).thenReturn(relationDto);

        mockMvc.perform(post("/v1/movie-relations")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.movieId").value(100))
                .andExpect(jsonPath("$.relatedMovieId").value(101))
                .andExpect(jsonPath("$.relationTypeId").value(2));
    }

    @Test
    void removeRelation_ShouldReturnNoContent() throws Exception {
        doNothing().when(service).removeRelation(1L);

        mockMvc.perform(delete("/v1/movie-relations/1"))
                .andExpect(status().isNoContent());
    }
}
