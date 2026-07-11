package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;


public class DuplicateClassificationException extends ServiceExceptions {
    public DuplicateClassificationException(String message) {
        super(message);
    }
    
}
