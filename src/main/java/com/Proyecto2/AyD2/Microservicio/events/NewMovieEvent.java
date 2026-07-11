package com.Proyecto2.AyD2.Microservicio.events;

import lombok.AllArgsConstructor;
import lombok.Value;

@Value
@AllArgsConstructor
public class NewMovieEvent {
    private Long id;
    private String name;
}
