package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.ErrorResponse;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.*;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.movie.*;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.production.*;

/**
 * Manejador global de excepciones para el microservicio de catálogo.
 */
@RestControllerAdvice
public class CatalogExceptionHandler {

    @ExceptionHandler({
            NotFoundClasificationException.class,
            NotFoundClassificationException.class,
            NotFoundCompanyRoleException.class,
            NotFoundCountryException.class,
            NotFoundGenreException.class,
            NotFoundLanguageException.class,
            NotFoundRelationType.class,
            NotFoundStatusException.class,
            RolNotFoundException.class,
            NotFoundMovieException.class,
            NotFoundRelationException.class,
            NotFoundMoviePersonException.class,
            NotFoundMovieCompanyException.class,
            NotFoundPersonException.class,
            NotFoundExceptionPoster.class,
            NotFoundCompanyException.class
    })
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleNotFoundExceptions(ServiceExceptions ex) {
        return new ErrorResponse(ex.getMessage(), LocalDateTime.now());
    }

    @ExceptionHandler({
            DiplicateStatusException.class,
            DuplicateClassificationException.class,
            DuplicateComanyRoleException.class,
            DuplicateCountryException.class,
            DuplicateGenreException.class,
            DuplicateLanguageException.class,
            DuplicateMoviLanguageException.class,
            DuplicateMovieGenreException.class,
            DuplicateRelationTypeException.class,
            DuplicatedRolException.class,
            DuplicateMovieExceptions.class,
            DuplicateRelationException.class,
            DuplicateMoviePersonException.class,
            DuplicatePersonException.class,
            DuplicateMovieCompanyException.class,
            DuplicateCompanyException.class
    })
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleDuplicateExceptions(ServiceExceptions ex) {
        return new ErrorResponse(ex.getMessage(), LocalDateTime.now());
    }
}
