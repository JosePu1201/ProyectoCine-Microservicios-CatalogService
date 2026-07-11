package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.production;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

/**
 * Excepción lanzada cuando no se encuentra una empresa.
 */
public class NotFoundCompanyException extends ServiceExceptions {
    public NotFoundCompanyException(String message) {
        super(message);
    }
}
