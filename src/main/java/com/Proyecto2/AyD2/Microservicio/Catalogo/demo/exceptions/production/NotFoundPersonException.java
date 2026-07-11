package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.production;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

/**
 * Excepción lanzada cuando no se encuentra una persona.
 */
public class NotFoundPersonException extends ServiceExceptions {
    public NotFoundPersonException(String message) {
        super(message);
    }
}
