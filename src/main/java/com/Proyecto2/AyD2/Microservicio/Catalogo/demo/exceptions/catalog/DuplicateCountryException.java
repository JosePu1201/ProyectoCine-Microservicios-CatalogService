package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

/**
 * Excepción lanzada cuando se intenta crear un país duplicado.
 */
public class DuplicateCountryException extends ServiceExceptions {
    public DuplicateCountryException(String message) {
        super(message);
    }
}
