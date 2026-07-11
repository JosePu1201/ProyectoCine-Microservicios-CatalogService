package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

public class NotFoundLanguageException extends ServiceExceptions {
    public NotFoundLanguageException(String message) {
        super(message);
    }
}
