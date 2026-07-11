package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.production;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

/**
 * Excepción lanzada cuando no se encuentra una relación película-persona.
 */
public class NotFoundMoviePersonException extends ServiceExceptions {
    public NotFoundMoviePersonException(String message) {
        super(message);
    }
}
