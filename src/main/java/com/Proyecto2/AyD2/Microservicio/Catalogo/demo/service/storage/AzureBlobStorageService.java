package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.storage;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.azure.storage.blob.BlobContainerClient;
import com.azure.storage.blob.BlobContainerClientBuilder;
import com.azure.storage.blob.BlobServiceClient;
import com.azure.storage.blob.BlobServiceClientBuilder;
import com.azure.storage.blob.models.BlobHttpHeaders;
import com.azure.storage.blob.specialized.BlockBlobClient;

@Service
public class AzureBlobStorageService implements FileStorageService {

    private static final DateTimeFormatter FILE_DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
    private final String connectionString;
    private final String containerName;
    private volatile BlobContainerClient containerClient;

    public AzureBlobStorageService(
            @Value("${azure.storage.connection-string:}") String connectionString,
            @Value("${azure.storage.container-name:posters}") String containerName) {
        this.connectionString = connectionString;
        this.containerName = containerName;
    }

    @Override
    public String uploadPosterImage(MultipartFile file, Long anuncioId, LocalDateTime createdAt) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("La imagen del poster es obligatoria");
        }

        String contentType = file.getContentType();
        if (!StringUtils.hasText(contentType) || !contentType.toLowerCase(Locale.ROOT).startsWith("image/")) {
            throw new IllegalArgumentException("El archivo adjunto debe ser una imagen válida");
        }

        String extension = getExtension(file.getOriginalFilename());
        String blobName = String.format(
                "poster-%d-%s-imagen-pelicula%s",
                anuncioId,
                createdAt.format(FILE_DATE_FORMATTER),
                extension);

        BlockBlobClient blobClient = getContainerClient().getBlobClient(blobName).getBlockBlobClient();

        try {
            blobClient.upload(new java.io.ByteArrayInputStream(file.getBytes()), file.getSize(), true);
            blobClient.setHttpHeaders(new BlobHttpHeaders().setContentType(contentType));
        } catch (IOException ex) {
            throw new IllegalStateException("No fue posible subir la imagen a Azure Blob Storage", ex);
        }

        return blobClient.getBlobUrl();
    }

    @Override
    public String uploadPerfilImage(MultipartFile file, Long perfilId) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("La imagen de perfil es obligatoria");
        }

        String contentType = file.getContentType();
        if (!StringUtils.hasText(contentType) || !contentType.toLowerCase(Locale.ROOT).startsWith("image/")) {
            throw new IllegalArgumentException("El archivo adjunto debe ser una imagen válida");
        }

        String extension = getExtension(file.getOriginalFilename());
        String blobName = String.format(
                "perfil-%d-imagen-perfil%s",
                perfilId,
                extension);

        BlockBlobClient blobClient = getContainerClient().getBlobClient(blobName).getBlockBlobClient();

        try {
            blobClient.upload(new java.io.ByteArrayInputStream(file.getBytes()), file.getSize(), true);
            blobClient.setHttpHeaders(new BlobHttpHeaders().setContentType(contentType));
        } catch (IOException ex) {
            throw new IllegalStateException("No fue posible subir la imagen de perfil a Azure Blob Storage", ex);
        }

        return blobClient.getBlobUrl();
    }

    @Override
    public String uploadEdicionPdf(MultipartFile file, Long idRevista, Integer numeroEdicion) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("El archivo PDF de la edición es obligatorio");
        }

        String contentType = file.getContentType();
        if (!StringUtils.hasText(contentType) || !contentType.toLowerCase(Locale.ROOT).equals("application/pdf")) {
            throw new IllegalArgumentException("El archivo adjunto debe ser un documento PDF válido");
        }

        String extension = getExtension(file.getOriginalFilename());
        String blobName = String.format(
                "revista-%d-edicion-%d%s",
                idRevista,
                numeroEdicion,
                extension);

        BlockBlobClient blobClient = getContainerClient().getBlobClient(blobName).getBlockBlobClient();

        try {
            blobClient.upload(new java.io.ByteArrayInputStream(file.getBytes()), file.getSize(), true);
            blobClient.setHttpHeaders(new BlobHttpHeaders().setContentType(contentType));
        } catch (IOException ex) {
            throw new IllegalStateException("No fue posible subir el PDF de la edición a Azure Blob Storage", ex);
        }

        return blobClient.getBlobUrl();
    }

    private BlobContainerClient getContainerClient() {
        if (Objects.nonNull(containerClient)) {
            return containerClient;
        }

        synchronized (this) {
            if (Objects.nonNull(containerClient)) {
                return containerClient;
            }

            if (!StringUtils.hasText(connectionString)) {
                throw new IllegalStateException(
                        "La propiedad azure.storage.connection-string es obligatoria para subir archivos");
            }

            BlobServiceClient serviceClient = new BlobServiceClientBuilder()
                    .connectionString(connectionString)
                    .buildClient();

            BlobContainerClient currentClient = new BlobContainerClientBuilder()
                    .connectionString(connectionString)
                    .containerName(containerName)
                    .buildClient();

            if (!currentClient.exists()) {
                serviceClient.createBlobContainer(containerName);
            }

            containerClient = currentClient;
            return containerClient;
        }
    }

    private String getExtension(String fileName) {
        if (!StringUtils.hasText(fileName) || !fileName.contains(".")) {
            return ".bin";
        }

        return fileName.substring(fileName.lastIndexOf('.')).toLowerCase(Locale.ROOT);
    }
}
