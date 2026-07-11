package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

public class NotFoundClassificationException extends ServiceExceptions {
    public NotFoundClassificationException(String message) {
        super(message);
    }
    
}
