package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

public class DuplicateMovieGenreException extends ServiceExceptions {
    public DuplicateMovieGenreException(String message) {
        super(message);
    }
    
}
