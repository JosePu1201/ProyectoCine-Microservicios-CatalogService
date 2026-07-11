package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.event.movie;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MovieCreatedEvent implements Serializable {
    private Long id;
    private String title;
}
