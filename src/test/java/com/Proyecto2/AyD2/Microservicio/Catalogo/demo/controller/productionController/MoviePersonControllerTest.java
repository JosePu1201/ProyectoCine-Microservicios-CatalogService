package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.productionController;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.production.MoviePersonDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.CatalogExceptionHandler;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.productionService.MoviePersonService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
public class MoviePersonControllerTest {

    private MockMvc mockMvc;

    @Mock
    private MoviePersonService service;

    private MoviePersonDTO responseDto;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new MoviePersonController(service))
                .setControllerAdvice(new CatalogExceptionHandler())
                .setMessageConverters(new org.springframework.http.converter.json.MappingJackson2HttpMessageConverter())
                .build();

        responseDto = new MoviePersonDTO(1L, "Keanu Reeves", "Actor", "Neo");
    }

    @Test
    void getPersonsByMovieId_ShouldReturnList() throws Exception {
        when(service.getPersonsByMovieId(100L)).thenReturn(List.of(responseDto));

        mockMvc.perform(get("/v1/movie-persons/movie/100"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].fullName").value("Keanu Reeves"))
                .andExpect(jsonPath("$[0].role").value("Actor"))
                .andExpect(jsonPath("$[0].characterName").value("Neo"));
    }

    @Test
    void addPersonToMovie_ShouldReturnCreated() throws Exception {
        when(service.addPersonToMovie(anyLong(), anyLong(), anyLong(), anyString())).thenReturn(responseDto);

        mockMvc.perform(post("/v1/movie-persons")
                .param("movieId", "100")
                .param("personId", "5")
                .param("roleId", "2")
                .param("characterName", "Neo"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.fullName").value("Keanu Reeves"))
                .andExpect(jsonPath("$.role").value("Actor"))
                .andExpect(jsonPath("$.characterName").value("Neo"));
    }

    @Test
    void removePersonFromMovie_ShouldReturnNoContent() throws Exception {
        doNothing().when(service).removePersonFromMovie(1L);

        mockMvc.perform(delete("/v1/movie-persons/1"))
                .andExpect(status().isNoContent());
    }
}
