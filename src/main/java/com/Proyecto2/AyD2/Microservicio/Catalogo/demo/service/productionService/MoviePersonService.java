package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.productionService;

import java.util.List;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.production.MoviePersonDTO;

/**
 * Interfaz para el servicio de gestión de personal asignado a películas.
 */
public interface MoviePersonService {
    /**
     * Asigna una persona con un rol específico a una película.
     */
    MoviePersonDTO addPersonToMovie(Long movieId, Long personId, Long roleId, String characterName);

    /**
     * Elimina una asignación de persona a película.
     * @param id ID de la asignación.
     */
    void removePersonFromMovie(Long id);

    /**
     * Obtiene todo el personal asignado a una película.
     */
    List<MoviePersonDTO> getPersonsByMovieId(Long movieId);
}
