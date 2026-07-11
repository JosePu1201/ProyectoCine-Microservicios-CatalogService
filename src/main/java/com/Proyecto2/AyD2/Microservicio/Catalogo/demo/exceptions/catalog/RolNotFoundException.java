package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

public class RolNotFoundException extends ServiceExceptions {
    public RolNotFoundException(String message) {
        super(message);
    }
    
}
