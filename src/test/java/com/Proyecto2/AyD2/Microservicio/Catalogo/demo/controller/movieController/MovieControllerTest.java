package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.movieController;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.ClassificationDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.StatusDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieFinancialDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieFullResponseDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieResponseDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.CatalogExceptionHandler;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.movieService.MovieService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
public class MovieControllerTest {

        private MockMvc mockMvc;

        @Mock
        private MovieService service;

        private ObjectMapper objectMapper = new ObjectMapper();

        private MovieResponseDTO movieResponseDto;
        private MovieFullResponseDTO movieFullResponseDto;
        private MovieFinancialDTO movieFinancialDto;

        @BeforeEach
        void setUp() {
                mockMvc = MockMvcBuilders.standaloneSetup(new MovieController(service))
                                .setControllerAdvice(new CatalogExceptionHandler())
                                .setMessageConverters(
                                                new org.springframework.http.converter.json.MappingJackson2HttpMessageConverter())
                                .build();

                StatusDTO statusDto = new StatusDTO(1L, "Released");
                ClassificationDTO classificationDto = new ClassificationDTO(1L, "PG-13", "Parents Strongly Cautioned");

                movieResponseDto = new MovieResponseDTO(
                                1L,
                                "Inception",
                                "A thief who steals corporate secrets...",
                                148,
                                2010,
                                List.of(),
                                List.of(),
                                statusDto,
                                classificationDto);

                movieFinancialDto = new MovieFinancialDTO(1L, new BigDecimal("160000000"), new BigDecimal("828322032"));

                movieFullResponseDto = new MovieFullResponseDTO(
                                1L,
                                "Inception",
                                "A thief who steals corporate secrets...",
                                148,
                                2010,
                                statusDto,
                                classificationDto,
                                movieFinancialDto,
                                List.of(),
                                List.of(),
                                List.of(),
                                List.of(),
                                List.of(),
                                List.of(),
                                List.of());
        }

        @Test
        void getAllMovies_ShouldReturnList() throws Exception {
                when(service.getAllMovies()).thenReturn(List.of(movieResponseDto));

                mockMvc.perform(get("/v1/movies"))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$[0].id").value(1))
                                .andExpect(jsonPath("$[0].title").value("Inception"));
        }

        @Test
        void getAllMoviesFull_ShouldReturnList() throws Exception {
                when(service.getAllMoviesFull()).thenReturn(List.of(movieFullResponseDto));

                mockMvc.perform(get("/v1/movies/full"))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$[0].id").value(1))
                                .andExpect(jsonPath("$[0].title").value("Inception"))
                                .andExpect(jsonPath("$[0].financialData.budget").value(160000000));
        }

        @Test
        void getMovieById_ShouldReturnDto() throws Exception {
                when(service.getMovieById(1L)).thenReturn(movieResponseDto);

                mockMvc.perform(get("/v1/movies/1"))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.id").value(1))
                                .andExpect(jsonPath("$.title").value("Inception"));
        }

        @Test
        void createMovie_ShouldReturnCreated() throws Exception {
                MovieController.MovieCreateRequest requestBody = new MovieController.MovieCreateRequest(
                                movieResponseDto, movieFinancialDto);
                when(service.createMovie(any(MovieResponseDTO.class), any(MovieFinancialDTO.class)))
                                .thenReturn(movieResponseDto);

                mockMvc.perform(post("/v1/movies")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(requestBody)))
                                .andExpect(status().isCreated())
                                .andExpect(jsonPath("$.id").value(1))
                                .andExpect(jsonPath("$.title").value("Inception"));
        }

        @Test
        void updateMovie_ShouldReturnOk() throws Exception {
                when(service.updateMovie(eq(1L), any(MovieResponseDTO.class))).thenReturn(movieResponseDto);

                mockMvc.perform(put("/v1/movies/1")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(movieResponseDto)))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.id").value(1))
                                .andExpect(jsonPath("$.title").value("Inception"));
        }

        @Test
        void deleteMovie_ShouldReturnNoContent() throws Exception {
                doNothing().when(service).deleteMovie(1L);

                mockMvc.perform(delete("/v1/movies/1"))
                                .andExpect(status().isNoContent());
        }
}
