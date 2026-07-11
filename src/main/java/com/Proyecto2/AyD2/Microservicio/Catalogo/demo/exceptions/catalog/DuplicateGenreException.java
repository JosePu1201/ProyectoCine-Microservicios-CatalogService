package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

public class DuplicateGenreException extends ServiceExceptions {
    public DuplicateGenreException(String message) {
        super(message);
    }
    
}
