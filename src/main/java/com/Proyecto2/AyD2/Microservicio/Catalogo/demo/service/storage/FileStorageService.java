package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.storage;
import java.time.LocalDateTime;

import org.springframework.web.multipart.MultipartFile;

public interface FileStorageService {
    String uploadPosterImage(MultipartFile file, Long anuncioId, LocalDateTime createdAt);

    String uploadPerfilImage(MultipartFile file, Long perfilId);

    String uploadEdicionPdf(MultipartFile file, Long idRevista, Integer numeroEdicion);
}