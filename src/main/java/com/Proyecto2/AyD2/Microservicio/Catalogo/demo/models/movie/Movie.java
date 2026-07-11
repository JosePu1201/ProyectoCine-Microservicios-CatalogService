package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Classification;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Country;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Genre;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Language;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Status;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.production.MovieCompany;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.production.MoviePerson;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

/**
 * Entidad principal que representa el catálogo de películas y sus relaciones.
 */
@Entity
@Table(name = "movie")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title", nullable = false, length = 255)
    private String title;

    @Column(name = "original_title", length = 255)
    private String originalTitle;

    @Column(name = "synopsis", columnDefinition = "TEXT")
    private String synopsis;

    @Column(name = "duration_minutes")
    private Integer durationMinutes;

    @Column(name = "release_date")
    private LocalDate releaseDate;

    @Column(name = "release_year")
    private Integer releaseYear;

    @Column(name = "tagline", length = 500)
    private String tagline;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "status_id")
    private Status status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "classification_id")
    private Classification classification;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Relaciones @ManyToMany con tablas pivote simples

    @ManyToMany
    @JoinTable(name = "movie_genre", joinColumns = @JoinColumn(name = "movie_id"), inverseJoinColumns = @JoinColumn(name = "genre_id"))
    private Set<Genre> genres;

    @ManyToMany
    @JoinTable(name = "movie_language", joinColumns = @JoinColumn(name = "movie_id"), inverseJoinColumns = @JoinColumn(name = "language_id"))
    private Set<Language> languages;

    @ManyToMany
    @JoinTable(name = "movie_country", joinColumns = @JoinColumn(name = "movie_id"), inverseJoinColumns = @JoinColumn(name = "country_id"))
    private Set<Country> countries;

    // Relaciones bidireccionales con entidades intermedias y detalles

    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Poster> posters;

    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL)
    private List<MoviePerson> castAndCrew;

    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL)
    private List<MovieCompany> productionCompanies;

    @OneToOne(mappedBy = "movie", cascade = CascadeType.ALL)
    private MovieFinancial financialData;

    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL)
    private List<MovieRelation> relations;
}
