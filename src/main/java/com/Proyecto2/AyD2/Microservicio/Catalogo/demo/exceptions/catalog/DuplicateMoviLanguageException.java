package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog;


import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

public class DuplicateMoviLanguageException extends ServiceExceptions {
    public DuplicateMoviLanguageException(String message) {
        super(message);
    }
    
}
