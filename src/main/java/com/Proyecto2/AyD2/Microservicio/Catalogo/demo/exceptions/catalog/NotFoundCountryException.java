package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

/**
 * Excepción lanzada cuando no se encuentra un país.
 */
public class NotFoundCountryException extends ServiceExceptions {
    public NotFoundCountryException(String message) {
        super(message);
    }
}
