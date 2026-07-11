package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.productionController;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.production.MovieCompanyDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.CatalogExceptionHandler;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.productionService.MovieCompanyService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
public class MovieCompanyControllerTest {

    private MockMvc mockMvc;

    @Mock
    private MovieCompanyService service;

    private MovieCompanyDTO responseDto;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new MovieCompanyController(service))
                .setControllerAdvice(new CatalogExceptionHandler())
                .setMessageConverters(new org.springframework.http.converter.json.MappingJackson2HttpMessageConverter())
                .build();

        responseDto = new MovieCompanyDTO(1L, "Warner Bros.", "Productora");
    }

    @Test
    void getCompaniesByMovieId_ShouldReturnList() throws Exception {
        when(service.getCompaniesByMovieId(100L)).thenReturn(List.of(responseDto));

        mockMvc.perform(get("/v1/movie-companies/movie/100"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].companyName").value("Warner Bros."))
                .andExpect(jsonPath("$[0].companyRole").value("Productora"));
    }

    @Test
    void addCompanyToMovie_ShouldReturnCreated() throws Exception {
        when(service.addCompanyToMovie(anyLong(), anyLong(), anyLong())).thenReturn(responseDto);

        mockMvc.perform(post("/v1/movie-companies")
                .param("movieId", "100")
                .param("companyId", "5")
                .param("companyRoleId", "2"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.companyName").value("Warner Bros."))
                .andExpect(jsonPath("$.companyRole").value("Productora"));
    }

    @Test
    void removeCompanyFromMovie_ShouldReturnNoContent() throws Exception {
        doNothing().when(service).removeCompanyFromMovie(1L);

        mockMvc.perform(delete("/v1/movie-companies/1"))
                .andExpect(status().isNoContent());
    }
}
