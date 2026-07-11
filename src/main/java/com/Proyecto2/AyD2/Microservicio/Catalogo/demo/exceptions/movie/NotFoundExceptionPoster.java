package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.movie;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

public class NotFoundExceptionPoster extends ServiceExceptions {
    public NotFoundExceptionPoster(String message) {
        super(message);
    }
    
}
