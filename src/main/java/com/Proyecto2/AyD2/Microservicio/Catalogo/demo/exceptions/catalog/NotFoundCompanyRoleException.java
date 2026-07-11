package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.ServiceExceptions;

public class NotFoundCompanyRoleException extends ServiceExceptions {
    public NotFoundCompanyRoleException(String message) {
        super(message);
    }
    
}
