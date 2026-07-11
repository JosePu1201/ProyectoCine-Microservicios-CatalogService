package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.catalogController;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.CountryDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.CatalogExceptionHandler;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService.CountryService;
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
public class CountryControllerTest {

    private MockMvc mockMvc;

    @Mock
    private CountryService service;

    private ObjectMapper objectMapper = new ObjectMapper();

    private CountryDTO responseDto;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new CountryController(service))
                .setControllerAdvice(new CatalogExceptionHandler())
                .setMessageConverters(new org.springframework.http.converter.json.MappingJackson2HttpMessageConverter())
                .build();

        responseDto = new CountryDTO(1L, "Guatemala");
    }

    @Test
    void getAllCountries_ShouldReturnList() throws Exception {
        when(service.getAllCountries()).thenReturn(List.of(responseDto));

        mockMvc.perform(get("/v1/countries"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Guatemala"));
    }

    @Test
    void getCountryById_ShouldReturnDto() throws Exception {
        when(service.getCountryById(1L)).thenReturn(responseDto);

        mockMvc.perform(get("/v1/countries/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Guatemala"));
    }

    @Test
    void createCountry_ShouldReturnCreated() throws Exception {
        CountryDTO req = new CountryDTO(null, "Guatemala");
        when(service.createCountry(any(CountryDTO.class))).thenReturn(responseDto);

        mockMvc.perform(post("/v1/countries")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Guatemala"));
    }

    @Test
    void updateCountry_ShouldReturnOk() throws Exception {
        CountryDTO req = new CountryDTO(1L, "Updated Country");
        CountryDTO updatedResponse = new CountryDTO(1L, "Updated Country");
        when(service.updateCountry(eq(1L), any(CountryDTO.class))).thenReturn(updatedResponse);

        mockMvc.perform(put("/v1/countries/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Updated Country"));
    }

    @Test
    void deleteCountry_ShouldReturnNoContent() throws Exception {
        doNothing().when(service).deleteCountry(1L);

        mockMvc.perform(delete("/v1/countries/1"))
                .andExpect(status().isNoContent());
    }
}
