package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.movie;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

/**
 * Excepción lanzada cuando una relación entre películas ya existe.
 */
public class DuplicateRelationException extends ServiceExceptions {
    public DuplicateRelationException(String message) {
        super(message);
    }
}
