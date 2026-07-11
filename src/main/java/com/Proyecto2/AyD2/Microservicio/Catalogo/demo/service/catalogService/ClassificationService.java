package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService;

import java.util.List;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.ClassificationDTO;

public interface ClassificationService {
        ClassificationDTO getClassificationById(Long id);
        List<ClassificationDTO> getAllClassifications();
        ClassificationDTO createClassification(ClassificationDTO dto);
        void deleteClassification(Long id);
        ClassificationDTO updateClassification(Long id, ClassificationDTO classificationDTO);
}
