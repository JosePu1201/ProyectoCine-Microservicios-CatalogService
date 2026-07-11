package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.RelationType;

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
 * Define las conexiones lógicas entre películas (ej. El Padrino II es secuela
 * de El Padrino).
 */
@Entity
@Table(name = "movie_relation")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MovieRelation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "movie_id")
    private Movie movie;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "related_movie_id")
    private Movie relatedMovie;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "relation_type_id")
    private RelationType relationType;
}
