package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.movieController;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieFinancialDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.CatalogExceptionHandler;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.movieService.MovieFinancialService;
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

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
public class MovieFinancialControllerTest {

    private MockMvc mockMvc;

    @Mock
    private MovieFinancialService service;

    private ObjectMapper objectMapper = new ObjectMapper();

    private MovieFinancialDTO financialsDto;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new MovieFinancialController(service))
                .setControllerAdvice(new CatalogExceptionHandler())
                .setMessageConverters(new org.springframework.http.converter.json.MappingJackson2HttpMessageConverter())
                .build();

        financialsDto = new MovieFinancialDTO(1L, new BigDecimal("160000000"), new BigDecimal("828322032"));
    }

    @Test
    void getFinancialsByMovieId_ShouldReturnDto() throws Exception {
        when(service.getFinancialsByMovieId(100L)).thenReturn(financialsDto);

        mockMvc.perform(get("/v1/movie-financials/movie/100"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.budget").value(160000000))
                .andExpect(jsonPath("$.revenue").value(828322032));
    }

    @Test
    void updateFinancials_ShouldReturnOk() throws Exception {
        when(service.updateFinancials(eq(100L), any(MovieFinancialDTO.class))).thenReturn(financialsDto);

        mockMvc.perform(put("/v1/movie-financials/movie/100")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(financialsDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.budget").value(160000000));
    }
}
