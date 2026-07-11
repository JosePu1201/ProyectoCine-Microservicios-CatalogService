package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Datos financieros de una película.
 * Utiliza movie_id como llave primaria compartida (Relación OneToOne).
 */
@Entity
@Table(name = "movie_financial")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MovieFinancial {

    @Id
    @Column(name = "movie_id")
    private Long movieId;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "movie_id")
    private Movie movie;

    @Column(name = "budget", precision = 19, scale = 2)
    private BigDecimal budget;

    @Column(name = "revenue", precision = 19, scale = 2)
    private BigDecimal revenue;
}
