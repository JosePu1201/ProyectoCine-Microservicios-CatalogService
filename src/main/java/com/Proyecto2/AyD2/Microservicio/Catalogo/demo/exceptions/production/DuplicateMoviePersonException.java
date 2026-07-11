package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.production;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

/**
 * Excepción lanzada cuando una persona ya tiene el mismo rol en una película.
 */
public class DuplicateMoviePersonException extends ServiceExceptions {
    public DuplicateMoviePersonException(String message) {
        super(message);
    }
}
