package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.movie;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

/**
 * Excepción lanzada cuando no se encuentra una relación entre películas.
 */
public class NotFoundRelationException extends ServiceExceptions {
    public NotFoundRelationException(String message) {
        super(message);
    }
}
