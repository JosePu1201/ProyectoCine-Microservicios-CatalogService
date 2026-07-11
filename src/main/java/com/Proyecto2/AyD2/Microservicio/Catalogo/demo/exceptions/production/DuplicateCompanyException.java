package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.production;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

/**
 * Excepción lanzada cuando una empresa ya existe.
 */
public class DuplicateCompanyException extends ServiceExceptions {
    public DuplicateCompanyException(String message) {
        super(message);
    }
}
