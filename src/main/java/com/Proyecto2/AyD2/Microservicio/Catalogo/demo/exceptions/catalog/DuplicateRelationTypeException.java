package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

public class DuplicateRelationTypeException extends ServiceExceptions {
    public DuplicateRelationTypeException(String message) {
        super(message);
    }
    
}
