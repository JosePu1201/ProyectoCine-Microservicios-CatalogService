package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.production;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

/**
 * Excepción lanzada cuando una persona ya existe.
 */
public class DuplicatePersonException extends ServiceExceptions {
    public DuplicatePersonException(String message) {
        super(message);
    }
}
