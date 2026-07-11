package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.controller.productionController;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.production.PersonDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.CatalogExceptionHandler;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.productionService.PersonService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
public class PersonControllerTest {

    private MockMvc mockMvc;

    @Mock
    private PersonService service;

    private ObjectMapper objectMapper = new ObjectMapper()
            .registerModule(new com.fasterxml.jackson.datatype.jsr310.JavaTimeModule())
            .configure(com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);

    private PersonDTO responseDto;

    @BeforeEach
    void setUp() {
        org.springframework.http.converter.json.MappingJackson2HttpMessageConverter converter = 
                new org.springframework.http.converter.json.MappingJackson2HttpMessageConverter();
        converter.setObjectMapper(objectMapper);

        mockMvc = MockMvcBuilders.standaloneSetup(new PersonController(service))
                .setControllerAdvice(new CatalogExceptionHandler())
                .setMessageConverters(converter)
                .build();

        responseDto = new PersonDTO(1L, "Keanu Reeves", LocalDate.of(1964, 9, 2), "Canada");
    }

    @Test
    void getAllPersons_ShouldReturnList() throws Exception {
        when(service.getAllPersons()).thenReturn(List.of(responseDto));

        mockMvc.perform(get("/v1/persons"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].fullName").value("Keanu Reeves"))
                .andExpect(jsonPath("$[0].birthDate").value("1964-09-02"))
                .andExpect(jsonPath("$[0].country").value("Canada"));
    }

    @Test
    void getPersonById_ShouldReturnDto() throws Exception {
        when(service.getPersonById(1L)).thenReturn(responseDto);

        mockMvc.perform(get("/v1/persons/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.fullName").value("Keanu Reeves"))
                .andExpect(jsonPath("$.birthDate").value("1964-09-02"))
                .andExpect(jsonPath("$.country").value("Canada"));
    }

    @Test
    void createPerson_ShouldReturnCreated() throws Exception {
        PersonDTO req = new PersonDTO(null, "Keanu Reeves", LocalDate.of(1964, 9, 2), "Canada");
        when(service.createPerson(any(PersonDTO.class))).thenReturn(responseDto);

        mockMvc.perform(post("/v1/persons")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.fullName").value("Keanu Reeves"));
    }

    @Test
    void updatePerson_ShouldReturnOk() throws Exception {
        PersonDTO req = new PersonDTO(1L, "Keanu Reeves Updated", LocalDate.of(1964, 9, 2), "Canada");
        PersonDTO updatedResponse = new PersonDTO(1L, "Keanu Reeves Updated", LocalDate.of(1964, 9, 2), "Canada");
        when(service.updatePerson(eq(1L), any(PersonDTO.class))).thenReturn(updatedResponse);

        mockMvc.perform(put("/v1/persons/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.fullName").value("Keanu Reeves Updated"));
    }

    @Test
    void deletePerson_ShouldReturnNoContent() throws Exception {
        doNothing().when(service).deletePerson(1L);

        mockMvc.perform(delete("/v1/persons/1"))
                .andExpect(status().isNoContent());
    }
}
