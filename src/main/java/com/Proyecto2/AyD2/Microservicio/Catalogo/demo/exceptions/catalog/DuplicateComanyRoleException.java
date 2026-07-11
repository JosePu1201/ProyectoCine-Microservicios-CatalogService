package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

public class DuplicateComanyRoleException extends ServiceExceptions {
    public DuplicateComanyRoleException(String message) {
        super(message);
    }
    
}
