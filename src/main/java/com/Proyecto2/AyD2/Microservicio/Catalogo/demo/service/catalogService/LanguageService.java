package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService;

import java.util.List;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.LanguageDTO;

/**
 * Servicio para gestionar idiomas en el catálogo de películas.
 */
public interface LanguageService {

    LanguageDTO getLanguageById(Long id);


    List<LanguageDTO> getAllLanguages();

    LanguageDTO createLanguage(LanguageDTO dto);


    LanguageDTO updateLanguage(Long id, LanguageDTO dto);

 
    void deleteLanguage(Long id);
}
