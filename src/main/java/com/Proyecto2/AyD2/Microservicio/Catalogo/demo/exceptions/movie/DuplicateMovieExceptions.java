package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.movie;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

public abstract class DuplicateMovieExceptions extends ServiceExceptions {
    public DuplicateMovieExceptions(String message) {
        super(message);
    }
    
}
