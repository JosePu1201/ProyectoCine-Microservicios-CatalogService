package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.catalogController;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.MovieGenreDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.CatalogExceptionHandler;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService.MovieGenreService;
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
public class MovieGenreControllerTest {

    private MockMvc mockMvc;

    @Mock
    private MovieGenreService service;

    private ObjectMapper objectMapper = new ObjectMapper();

    private MovieGenreDTO responseDto;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new MovieGenreController(service))
                .setControllerAdvice(new CatalogExceptionHandler())
                .setMessageConverters(new org.springframework.http.converter.json.MappingJackson2HttpMessageConverter())
                .build();

        responseDto = new MovieGenreDTO(1L, 100L, 5L);
    }

    @Test
    void getGenresByMovieId_ShouldReturnList() throws Exception {
        when(service.getGenresByMovieId(100L)).thenReturn(List.of(responseDto));

        mockMvc.perform(get("/v1/movie-genres/movie/100"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].movieId").value(100))
                .andExpect(jsonPath("$[0].genreId").value(5));
    }

    @Test
    void addGenreToMovie_ShouldReturnCreated() throws Exception {
        MovieGenreDTO req = new MovieGenreDTO(null, 100L, 5L);
        when(service.addGenreToMovie(any(MovieGenreDTO.class))).thenReturn(responseDto);

        mockMvc.perform(post("/v1/movie-genres")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.movieId").value(100))
                .andExpect(jsonPath("$.genreId").value(5));
    }

    @Test
    void removeGenreFromMovie_ShouldReturnNoContent() throws Exception {
        doNothing().when(service).removeGenreFromMovie(1L);

        mockMvc.perform(delete("/v1/movie-genres/1"))
                .andExpect(status().isNoContent());
    }
}
