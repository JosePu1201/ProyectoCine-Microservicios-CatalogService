package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService;

import java.util.List;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.CountryDTO;

/**
 * Interfaz para la gestión de países en el catálogo de películas.
 */
public interface CountryService {

    CountryDTO getCountryById(Long id);

    List<CountryDTO> getAllCountries();


    CountryDTO createCountry(CountryDTO dto);


    CountryDTO updateCountry(Long id, CountryDTO dto);

    void deleteCountry(Long id);
}
