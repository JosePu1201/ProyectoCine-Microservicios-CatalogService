package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.movie;

import org.mapstruct.Mapper;


import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieFinancialDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieRelationDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieResponseDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieFullResponseDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.PosterDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie.Movie;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie.MovieFinancial;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie.MovieRelation;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie.Poster;
import org.mapstruct.Mapping;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.catalog.CatalogMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.production.ProductionMapper;

/**
 * Mapper para entidades de película y sus DTOs.
 */
@Mapper(componentModel = "spring", uses = {CatalogMapper.class, ProductionMapper.class})
public interface MovieMapper {
    MovieResponseDTO toMovieResponseDTO(Movie movie, MovieFinancial financial);
    Movie toMovie(MovieResponseDTO movieResponseDTO);

    MovieFinancialDTO toMovieFinancialDTO(MovieFinancial movie);

    MovieFinancial toMovieFinancial(MovieFinancialDTO financialDto);

    @Mapping(source = "movie.id", target = "movieId")
    @Mapping(source = "relatedMovie.id", target = "relatedMovieId")
    @Mapping(source = "relationType.id", target = "relationTypeId")
    MovieRelationDTO toMovieRelationDTO(MovieRelation movieRelation);

    @Mapping(source = "movieId", target = "movie.id")
    @Mapping(source = "relatedMovieId", target = "relatedMovie.id")
    @Mapping(source = "relationTypeId", target = "relationType.id")
    MovieRelation toMovieRelation(MovieRelationDTO movieRelationDTO);

    @Mapping(source = "movie.id", target = "movieId")
    PosterDTO toPosterDTO(Poster poster);

    Poster toPoster(PosterDTO posterDTO);

    MovieFullResponseDTO toMovieFullResponseDTO(Movie movie);
}
