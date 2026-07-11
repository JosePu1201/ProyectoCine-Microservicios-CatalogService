package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

public class DuplicateLanguageException extends ServiceExceptions {
    public DuplicateLanguageException(String message) {
        super(message);
    }
    
}
