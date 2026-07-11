package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.production;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

/**
 * Excepción lanzada cuando una empresa ya tiene el mismo rol en una película.
 */
public class DuplicateMovieCompanyException extends ServiceExceptions {
    public DuplicateMovieCompanyException(String message) {
        super(message);
    }
}
