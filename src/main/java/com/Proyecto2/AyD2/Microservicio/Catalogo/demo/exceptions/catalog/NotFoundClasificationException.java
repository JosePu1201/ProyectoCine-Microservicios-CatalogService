package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

public class NotFoundClasificationException extends ServiceExceptions {
    public NotFoundClasificationException(String message) {
        super(message);
    }
    
}
