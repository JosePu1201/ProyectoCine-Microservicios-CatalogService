package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.movieController;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.PosterDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.CatalogExceptionHandler;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.movieService.PosterService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
public class PosterControllerTest {

    private MockMvc mockMvc;

    @Mock
    private PosterService service;

    private PosterDTO posterDto;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new PosterController(service))
                .setControllerAdvice(new CatalogExceptionHandler())
                .setMessageConverters(new org.springframework.http.converter.json.MappingJackson2HttpMessageConverter())
                .build();

        posterDto = new PosterDTO(1L, 100L, "http://example.com/poster.jpg");
    }

    @Test
    void getPostersByMovieId_ShouldReturnList() throws Exception {
        when(service.getPostersByMovieId(100L)).thenReturn(List.of(posterDto));

        mockMvc.perform(get("/v1/posters/movie/100"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].movieId").value(100))
                .andExpect(jsonPath("$[0].imageUrl").value("http://example.com/poster.jpg"));
    }

    @Test
    void addPosterToMovie_ShouldReturnCreated() throws Exception {
        MockMultipartFile file = new MockMultipartFile(
                "file",
                "poster.jpg",
                MediaType.IMAGE_JPEG_VALUE,
                "fake image content".getBytes());

        when(service.addPosterToMovie(eq(100L), any(MultipartFile.class))).thenReturn(posterDto);

        mockMvc.perform(multipart("/v1/posters/movie/100")
                .file(file))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.movieId").value(100))
                .andExpect(jsonPath("$.imageUrl").value("http://example.com/poster.jpg"));
    }

    @Test
    void deletePoster_ShouldReturnNoContent() throws Exception {
        doNothing().when(service).deletePoster(1L);

        mockMvc.perform(delete("/v1/posters/1"))
                .andExpect(status().isNoContent());
    }
}
