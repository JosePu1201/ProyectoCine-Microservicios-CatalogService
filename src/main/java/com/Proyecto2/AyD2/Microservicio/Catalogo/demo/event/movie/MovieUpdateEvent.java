package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.event.movie;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MovieUpdateEvent {
    private long id;
    private String title;
}
