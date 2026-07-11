package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.LanguageDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.DuplicateLanguageException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.NotFoundLanguageException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.catalog.CatalogMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Language;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.LanguageRepository;

/**
 * Pruebas unitarias para LanguageServiceImplements siguiendo BDD y AssertJ.
 */
@ExtendWith(MockitoExtension.class)
class LanguageServiceImplementsTest {

    @Mock
    private LanguageRepository repository;

    @Spy
    private CatalogMapper catalogMapper = org.mapstruct.factory.Mappers.getMapper(CatalogMapper.class);

    @InjectMocks
    private LanguageServiceImplements service;


        @Test
        void shouldReturnLanguageDTOWhenIdExists() {
            // Given
            Language language = new Language(1L, "English");
            LanguageDTO dto = new LanguageDTO(1L, "English");
            when(repository.findById(1L)).thenReturn(Optional.of(language));
            when(catalogMapper.toLanguageDTO(language)).thenReturn(dto);
            // When
            LanguageDTO result = service.getLanguageById(1L);
            // Then
            assertThat(result.id()).isEqualTo(1L);
            assertThat(result.name()).isEqualTo("English");
            verify(repository).findById(1L);
            verify(catalogMapper).toLanguageDTO(language);
        }

        @Test
        void shouldThrowNotFoundLanguageExceptionWhenIdDoesNotExist() {
            // Given
            when(repository.findById(2L)).thenReturn(Optional.empty());
            // When / Then
            assertThatThrownBy(() -> service.getLanguageById(2L))
                    .isInstanceOf(NotFoundLanguageException.class)
                    .hasMessageContaining("Language not found");
            verify(repository).findById(2L);
        }
    

        @Test
        void shouldReturnListOfLanguageDTOs() {
            // Given
            List<Language> languages = Arrays.asList(
                    new Language(1L, "English"),
                    new Language(2L, "Spanish")
            );
            when(repository.findAll()).thenReturn(languages);
            // When
            List<LanguageDTO> result = service.getAllLanguages();
            // Then
            assertThat(result).hasSize(2)
                    .extracting(LanguageDTO::name)
                    .containsExactlyInAnyOrder("English", "Spanish");
            verify(repository).findAll();
        }

        @Test
        void shouldReturnEmptyListWhenNoLanguagesExist() {
            // Given
            when(repository.findAll()).thenReturn(Collections.emptyList());
            // When
            List<LanguageDTO> result = service.getAllLanguages();
            // Then
            assertThat(result).isEmpty();
            verify(repository).findAll();
        }
    

        @Test
        void shouldCreateLanguageWhenNameIsUnique() {
            // Given
            LanguageDTO dto = new LanguageDTO(null, "French");
            when(repository.existsByNameIgnoreCase("French")).thenReturn(false);
            Language saved = new Language(3L, "French");
            when(repository.save(any(Language.class))).thenReturn(saved);
            // When
            LanguageDTO result = service.createLanguage(dto);
            // Then
            assertThat(result.id()).isEqualTo(3L);
            assertThat(result.name()).isEqualTo("French");
            verify(repository).existsByNameIgnoreCase("French");
            verify(repository).save(any(Language.class));
        }

        @Test
        void shouldThrowDuplicateLanguageExceptionWhenNameExists() {
            // Given
            LanguageDTO dto = new LanguageDTO(null, "French");
            when(repository.existsByNameIgnoreCase("French")).thenReturn(true);
            // When / Then
            assertThatThrownBy(() -> service.createLanguage(dto))
                    .isInstanceOf(DuplicateLanguageException.class)
                    .hasMessageContaining("Language name already exists");
            verify(repository).existsByNameIgnoreCase("French");
            verify(repository, never()).save(any(Language.class));
        }
    


        @Test
        void shouldUpdateLanguageWhenIdExistsAndNameIsUnique() {
            // Given
            Language existing = new Language(1L, "English");
            LanguageDTO dto = new LanguageDTO(null, "German");
            when(repository.findById(1L)).thenReturn(Optional.of(existing));
            when(repository.existsByNameIgnoreCase("German")).thenReturn(false);
            Language updated = new Language(1L, "German");
            when(repository.save(any(Language.class))).thenReturn(updated);
            // When
            LanguageDTO result = service.updateLanguage(1L, dto);
            // Then
            assertThat(result.id()).isEqualTo(1L);
            assertThat(result.name()).isEqualTo("German");
            verify(repository).findById(1L);
            verify(repository).existsByNameIgnoreCase("German");
            verify(repository).save(any(Language.class));
        }

        @Test
        void shouldThrowNotFoundLanguageExceptionWhenIdDoesNotExistTwo() {
            // Given
            LanguageDTO dto = new LanguageDTO(null, "German");
            when(repository.findById(2L)).thenReturn(Optional.empty());
            // When / Then
            assertThatThrownBy(() -> service.updateLanguage(2L, dto))
                    .isInstanceOf(NotFoundLanguageException.class)
                    .hasMessageContaining("Language not found");
            verify(repository).findById(2L);
            verify(repository, never()).save(any(Language.class));
        }

        @Test
        void shouldThrowDuplicateLanguageExceptionWhenNameExistsForAnotherLanguage() {
            // Given
            Language existing = new Language(1L, "English");
            LanguageDTO dto = new LanguageDTO(null, "Spanish");
            when(repository.findById(1L)).thenReturn(Optional.of(existing));
            when(repository.existsByNameIgnoreCase("Spanish")).thenReturn(true);
            // When / Then
            assertThatThrownBy(() -> service.updateLanguage(1L, dto))
                    .isInstanceOf(DuplicateLanguageException.class)
                    .hasMessageContaining("Language name already exists");
            verify(repository).findById(1L);
            verify(repository).existsByNameIgnoreCase("Spanish");
            verify(repository, never()).save(any(Language.class));
        }
    


        @Test
        void shouldDeleteLanguageWhenIdExists() {
            // Given
            Language existing = new Language(1L, "English");
            when(repository.findById(1L)).thenReturn(Optional.of(existing));
            doNothing().when(repository).delete(existing);
            // When
            service.deleteLanguage(1L);
            // Then
            verify(repository).findById(1L);
            verify(repository).delete(existing);
        }

        @Test
        void shouldThrowNotFoundLanguageExceptionWhenIdDoesNotExistThree() {
            // Given
            when(repository.findById(2L)).thenReturn(Optional.empty());
            // When / Then
            assertThatThrownBy(() -> service.deleteLanguage(2L))
                    .isInstanceOf(NotFoundLanguageException.class)
                    .hasMessageContaining("Language not found");
            verify(repository).findById(2L);
            verify(repository, never()).delete(any(Language.class));
        }
    }
