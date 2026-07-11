package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

public class DiplicateStatusException extends ServiceExceptions {
    public DiplicateStatusException(String message) {
        super(message);
    }
    
}
