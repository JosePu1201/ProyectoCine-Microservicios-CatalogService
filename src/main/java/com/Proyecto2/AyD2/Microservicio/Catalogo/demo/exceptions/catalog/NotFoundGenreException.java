package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

public class NotFoundGenreException extends ServiceExceptions {
    public NotFoundGenreException(String message) {
        super(message);
    }
    
}
