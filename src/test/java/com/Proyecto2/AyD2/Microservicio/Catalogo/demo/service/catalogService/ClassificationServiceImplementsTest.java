package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.ClassificationDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.catalog.CatalogMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Classification;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.ClassificationRepository;

@ExtendWith(MockitoExtension.class)
class ClassificationServiceImplementsTest {

    private static final Long CLASSIFICATION_ID = 1L;
    private static final String CLASSIFICATION_CODE = "PG-13";
    private static final String CLASSIFICATION_DESCRIPTION = "Parental Guidance Suggested";

    @InjectMocks
    private ClassificationServiceImplements classificationService;

    @Mock
    private ClassificationRepository classificationRepository;

    @Mock
    private CatalogMapper catalogMapper;

    private Classification classification;
    private ClassificationDTO classificationDTO;

    @BeforeEach
    void setUp() {
        classification = new Classification();
        classification.setId(CLASSIFICATION_ID);
        classification.setCode(CLASSIFICATION_CODE);
        classification.setDescription(CLASSIFICATION_DESCRIPTION);
        classificationDTO = new ClassificationDTO(CLASSIFICATION_ID, CLASSIFICATION_CODE, CLASSIFICATION_DESCRIPTION);
    }

    @Test
    void testCreateClassification() {
        when(classificationRepository.existsByCode(CLASSIFICATION_CODE)).thenReturn(false);
        when(catalogMapper.toClassification(classificationDTO)).thenReturn(classification);
        when(classificationRepository.save(any(Classification.class))).thenReturn(classification);
        when(catalogMapper.toClassificationDTO(classification)).thenReturn(classificationDTO);

        ClassificationDTO result = classificationService.createClassification(classificationDTO);

        assertNotNull(result);
        assertEquals(CLASSIFICATION_ID, result.id());
        assertEquals(CLASSIFICATION_CODE, result.code());
        assertEquals(CLASSIFICATION_DESCRIPTION, result.description());
        verify(classificationRepository).existsByCode(CLASSIFICATION_CODE);
        verify(catalogMapper).toClassification(classificationDTO);
        verify(classificationRepository).save(any(Classification.class));
        verify(catalogMapper).toClassificationDTO(classification);
    }

    @Test
    void testCreateClassificationDuplicate() {
        when(classificationRepository.existsByCode(CLASSIFICATION_CODE)).thenReturn(true);

        RuntimeException ex = assertThrows(RuntimeException.class, () -> classificationService.createClassification(classificationDTO));
        assertEquals("Classification with code " + CLASSIFICATION_CODE + " already exists", ex.getMessage());
        verify(classificationRepository).existsByCode(CLASSIFICATION_CODE);
        verify(classificationRepository, never()).save(any(Classification.class));
    }

    @Test
    void testGetAllClassifications() {
        List<Classification> classifications = List.of(classification);
        List<ClassificationDTO> classificationDTOs = List.of(classificationDTO);
        when(classificationRepository.findAll()).thenReturn(classifications);
        when(catalogMapper.toClassificationDTOList(classifications)).thenReturn(classificationDTOs);

        List<ClassificationDTO> result = classificationService.getAllClassifications();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(CLASSIFICATION_ID, result.get(0).id());
        verify(classificationRepository).findAll();
        verify(catalogMapper).toClassificationDTOList(classifications);
    }

    @Test
    void testGetClassificationById() {
        when(classificationRepository.findById(any(Long.class))).thenReturn(Optional.of(classification));
        when(catalogMapper.toClassificationDTO(classification)).thenReturn(classificationDTO);

        ClassificationDTO result = classificationService.getClassificationById(CLASSIFICATION_ID);

        assertNotNull(result);
        assertEquals(CLASSIFICATION_ID, result.id());
        assertEquals(CLASSIFICATION_CODE, result.code());
        verify(classificationRepository).findById(any(Long.class));
        verify(catalogMapper).toClassificationDTO(classification);
    }

    @Test
    void testGetClassificationByIdNotFound() {
        when(classificationRepository.findById(any(Long.class))).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> classificationService.getClassificationById(CLASSIFICATION_ID));
        assertEquals("Classification not found", ex.getMessage());
        verify(classificationRepository).findById(any(Long.class));
    }
}
