package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

public class DuplicatedRolException extends ServiceExceptions {
    public DuplicatedRolException(String message) {
        super(message);
    }
    
}
