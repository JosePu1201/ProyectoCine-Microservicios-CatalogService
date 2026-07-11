package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.catalogService;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.catalog.ClassificationDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.DuplicateClassificationException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.exceptions.catalog.NotFoundClassificationException;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.catalog.CatalogMapper;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.catalog.Classification;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.repository.catalogRepository.ClassificationRepository;

@Service
public class ClassificationServiceImplements implements ClassificationService {
    private final ClassificationRepository classificationRepository;
    private final CatalogMapper catalogMapper;

    public ClassificationServiceImplements(ClassificationRepository classificationRepository,
            CatalogMapper catalogMapper) {
        this.classificationRepository = classificationRepository;
        this.catalogMapper = catalogMapper;
    }

    @Override
    public ClassificationDTO createClassification(ClassificationDTO classificationDTO) {
        if (classificationRepository.existsByCode(classificationDTO.code())) {
            throw new DuplicateClassificationException(
                    "Classification with code " + classificationDTO.code() + " already exists");
        }
        Classification classification = catalogMapper.toClassification(classificationDTO);
        Classification saved = classificationRepository.save(classification);
        return catalogMapper.toClassificationDTO(saved);
    }

    @Override
    public ClassificationDTO updateClassification(Long id, ClassificationDTO classificationDTO) {

        return null;
    }

    @Override
    public void deleteClassification(Long id) {
        // Implementación para eliminar una clasificación
        // Reemplazar con la lógica real
    }

    @Override
    public List<ClassificationDTO> getAllClassifications() {
        List<Classification> classifications = classificationRepository.findAll();
        return catalogMapper.toClassificationDTOList(classifications);
    }

    @Override
    public ClassificationDTO getClassificationById(Long id) {
        Classification classification = classificationRepository.findById(id)
                .orElseThrow(() -> new NotFoundClassificationException("Classification not found"));
        return catalogMapper.toClassificationDTO(classification);
    }

}
