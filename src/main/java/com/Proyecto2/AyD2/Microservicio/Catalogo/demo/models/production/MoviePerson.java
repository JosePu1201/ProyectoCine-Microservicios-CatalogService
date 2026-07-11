package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.production;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Role;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie.Movie;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Entidad intermedia para asociar personas y sus roles con una película.
 * Incluye el nombre del personaje interpretado.
 */
@Entity
@Table(name = "movie_person")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MoviePerson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "movie_id")
    private Movie movie;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "person_id")
    private Person person;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "role_id")
    private Role role;

    @Column(name = "character_name", length = 255)
    private String characterName;
}
