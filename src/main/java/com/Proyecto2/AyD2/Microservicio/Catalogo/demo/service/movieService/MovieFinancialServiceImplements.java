package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.movieService;


import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.movie.MovieFinancialDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.movie.MovieMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.movie.MovieFinancial;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.movieRepository.MovieFinancialRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementación de MovieFinancialService.
 */
@Service
@RequiredArgsConstructor
public class MovieFinancialServiceImplements implements MovieFinancialService {

    private final MovieFinancialRepository repository;
    private final MovieMapper movieMaper;

    @Override
    public MovieFinancialDTO getFinancialsByMovieId(Long movieId) {
        MovieFinancial financial = repository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Financial data not found for movie with ID: " + movieId));
        return movieMaper.toMovieFinancialDTO(financial);
    }

    @Override
    @Transactional
    public MovieFinancialDTO updateFinancials(Long movieId, MovieFinancialDTO dto) {
        MovieFinancial financial = repository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Financial data not found for movie with ID: " + movieId));

        financial.setBudget(dto.budget());
        financial.setRevenue(dto.revenue());

        MovieFinancial updatedFinancial = repository.save(financial);
        return movieMaper.toMovieFinancialDTO(updatedFinancial);
    }
}