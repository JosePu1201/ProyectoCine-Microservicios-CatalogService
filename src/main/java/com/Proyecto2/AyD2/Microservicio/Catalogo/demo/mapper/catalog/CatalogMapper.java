package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.catalog;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.CountryDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.ClassificationDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.CompanyRoleDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.GenreDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.LanguageDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.MovieGenreDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.MovieLanguageDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.RelationTypeDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.RoleDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.StatusDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Classification;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.CompanyRole;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Country;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Genre;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Language;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.MovieGenre;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.MovieLanguage;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.RelationType;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Role;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Status;

/**
 * Mapper para entidades de catálogo y sus DTOs.
 */
@Mapper(componentModel = "spring")
public interface CatalogMapper {
    GenreDTO toGenreDTO(Genre genre);

    Genre toGenre(GenreDTO genreDTO);

    LanguageDTO toLanguageDTO(Language language);

    Language toLanguage(LanguageDTO languageDTO);

    StatusDTO toStatusDTO(Status status);

    Status toStatus(StatusDTO statusDTO);

    Classification toClassification(ClassificationDTO classificationDTO);

    ClassificationDTO toClassificationDTO(Classification classification);

    List<ClassificationDTO> toClassificationDTOList(List<Classification> classifications);

    CountryDTO toCountryDTO(Country country);

    Country toCountry(CountryDTO countryDTO);
    // --- Country mapping ---

    RoleDTO toRoleDTO(Role role);

    Role toRole(RoleDTO roleDTO);

    CompanyRoleDTO toCompanyRoleDTO(CompanyRole companyRole);

    CompanyRole toCompanyRole(CompanyRoleDTO companyRoleDTO);

    @Mapping(source = "movie.id", target = "movieId")
    @Mapping(source = "genre.id", target = "genreId")
    MovieGenreDTO toMovieGenreDTO(MovieGenre movieGenre);

    @Mapping(source = "movieId", target = "movie.id")
    @Mapping(source = "genreId", target = "genre.id")
    MovieGenre toMovieGenre(MovieGenreDTO movieGenreDTO);

    @Mapping(source = "movie.id", target = "movieId")
    @Mapping(source = "language.id", target = "languageId")
    MovieLanguageDTO toMovieLanguageDTO(MovieLanguage movieLanguage);

    @Mapping(source = "movieId", target = "movie.id")
    @Mapping(source = "languageId", target = "language.id")
    MovieLanguage toMovieLanguage(MovieLanguageDTO movieLanguageDTO);

    RelationType toRelationType(RelationTypeDTO relationTypeDTO);

    RelationTypeDTO toRelationTypeDTO(RelationType relationType);
}
