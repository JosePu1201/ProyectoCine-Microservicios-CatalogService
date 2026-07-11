package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.movie;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

public class NotFoundMovieException extends ServiceExceptions {
    public NotFoundMovieException(String message) {
        super(message);
    }
    
}
