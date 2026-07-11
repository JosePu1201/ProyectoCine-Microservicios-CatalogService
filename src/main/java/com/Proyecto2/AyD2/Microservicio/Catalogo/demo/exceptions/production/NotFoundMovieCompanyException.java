package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.production;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

/**
 * Excepción lanzada cuando no se encuentra una relación película-empresa.
 */
public class NotFoundMovieCompanyException extends ServiceExceptions {
    public NotFoundMovieCompanyException(String message) {
        super(message);
    }
}
