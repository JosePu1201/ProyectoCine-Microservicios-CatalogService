package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie;

import java.util.List;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.CountryDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.ClassificationDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.GenreDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.LanguageDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.StatusDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.production.MovieCompanyDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.production.MoviePersonDTO;

public record MovieFullResponseDTO(
        Long id,
        String title,
        String synopsis,
        Integer durationMinutes,
        Integer releaseYear,
        StatusDTO status,
        ClassificationDTO classification,
        MovieFinancialDTO financialData,
        List<GenreDTO> genres,
        List<LanguageDTO> languages,
        List<CountryDTO> countries,
        List<PosterDTO> posters,
        List<MoviePersonDTO> castAndCrew,
        List<MovieCompanyDTO> productionCompanies,
        List<MovieRelationDTO> relations
) {}
