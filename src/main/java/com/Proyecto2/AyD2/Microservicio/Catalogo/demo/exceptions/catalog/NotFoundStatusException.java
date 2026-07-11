package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

public class NotFoundStatusException extends ServiceExceptions {
    public NotFoundStatusException(String message) {
        super(message);
    }
    
}
