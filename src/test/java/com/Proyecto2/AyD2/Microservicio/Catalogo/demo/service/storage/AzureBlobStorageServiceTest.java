package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.service.storage;

import java.io.IOException;
import java.lang.reflect.Method;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import org.mockito.Mock;
import org.mockito.Mockito;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.multipart.MultipartFile;

import com.azure.storage.blob.BlobClient;
import com.azure.storage.blob.BlobContainerClient;
import com.azure.storage.blob.BlobContainerClientBuilder;
import com.azure.storage.blob.BlobServiceClient;
import com.azure.storage.blob.BlobServiceClientBuilder;
import com.azure.storage.blob.models.BlobHttpHeaders;
import com.azure.storage.blob.specialized.BlockBlobClient;

@ExtendWith(MockitoExtension.class)
class AzureBlobStorageServiceTest {

    private AzureBlobStorageService service;

    @Mock
    private BlobContainerClient containerClientMock;

    @Mock
    private BlobClient blobClientMock;

    @Mock
    private BlockBlobClient blockBlobClientMock;

    private static final String CONNECTION_STRING = "DefaultEndpointsProtocol=https;AccountName=test;AccountKey=dGVzdGtleQ==;EndpointSuffix=core.windows.net";
    private static final String CONTAINER_NAME = "posters";

    @BeforeEach
    void setUp() {
        service = new AzureBlobStorageService(CONNECTION_STRING, CONTAINER_NAME);
    }

    private void injectMockContainerClient() {
        ReflectionTestUtils.setField(service, "containerClient", containerClientMock);
    }

    private void setupBlobClientMocks() {
        when(containerClientMock.getBlobClient(anyString())).thenReturn(blobClientMock);
        when(blobClientMock.getBlockBlobClient()).thenReturn(blockBlobClientMock);
    }

    // ==========================================
    // uploadPosterImage Tests
    // ==========================================

    @Test
    void uploadPosterImage_Success() throws Exception {
        injectMockContainerClient();
        setupBlobClientMocks();

        MockMultipartFile file = new MockMultipartFile("file", "poster.jpg", "image/jpeg", "test image".getBytes());
        LocalDateTime createdAt = LocalDateTime.of(2026, 5, 25, 12, 0, 0);
        String expectedUrl = "https://azure.url/poster-1-20260525120000-imagen-pelicula.jpg";

        when(blockBlobClientMock.getBlobUrl()).thenReturn(expectedUrl);

        String result = service.uploadPosterImage(file, 1L, createdAt);

        assertNotNull(result);
        assertEquals(expectedUrl, result);
        verify(blockBlobClientMock).upload(any(), eq(file.getSize()), eq(true));
        verify(blockBlobClientMock).setHttpHeaders(any(BlobHttpHeaders.class));
    }

    @Test
    void uploadPosterImage_NullFile() {
        assertThrows(IllegalArgumentException.class, () -> service.uploadPosterImage(null, 1L, LocalDateTime.now()));
    }

    @Test
    void uploadPosterImage_EmptyFile() {
        MockMultipartFile file = new MockMultipartFile("file", "poster.jpg", "image/jpeg", new byte[0]);
        assertThrows(IllegalArgumentException.class, () -> service.uploadPosterImage(file, 1L, LocalDateTime.now()));
    }

    @Test
    void uploadPosterImage_NullContentType() {
        MockMultipartFile file = new MockMultipartFile("file", "poster.jpg", null, "test image".getBytes());
        assertThrows(IllegalArgumentException.class, () -> service.uploadPosterImage(file, 1L, LocalDateTime.now()));
    }

    @Test
    void uploadPosterImage_InvalidContentType() {
        MockMultipartFile file = new MockMultipartFile("file", "poster.txt", "text/plain", "test image".getBytes());
        assertThrows(IllegalArgumentException.class, () -> service.uploadPosterImage(file, 1L, LocalDateTime.now()));
    }

    @Test
    void uploadPosterImage_IOException() throws Exception {
        injectMockContainerClient();
        setupBlobClientMocks();

        MultipartFile fileMock = mock(MultipartFile.class);
        when(fileMock.isEmpty()).thenReturn(false);
        when(fileMock.getContentType()).thenReturn("image/png");
        when(fileMock.getOriginalFilename()).thenReturn("test.png");
        when(fileMock.getBytes()).thenThrow(new IOException("Simulated IO Exception"));

        LocalDateTime createdAt = LocalDateTime.now();

        assertThrows(IllegalStateException.class, () -> service.uploadPosterImage(fileMock, 1L, createdAt));
    }

    // ==========================================
    // uploadPerfilImage Tests
    // ==========================================

    @Test
    void uploadPerfilImage_Success() throws Exception {
        injectMockContainerClient();
        setupBlobClientMocks();

        MockMultipartFile file = new MockMultipartFile("file", "perfil.png", "image/png", "profile pic".getBytes());
        String expectedUrl = "https://azure.url/perfil-1-imagen-perfil.png";

        when(blockBlobClientMock.getBlobUrl()).thenReturn(expectedUrl);

        String result = service.uploadPerfilImage(file, 1L);

        assertNotNull(result);
        assertEquals(expectedUrl, result);
        verify(blockBlobClientMock).upload(any(), eq(file.getSize()), eq(true));
        verify(blockBlobClientMock).setHttpHeaders(any(BlobHttpHeaders.class));
    }

    @Test
    void uploadPerfilImage_NullFile() {
        assertThrows(IllegalArgumentException.class, () -> service.uploadPerfilImage(null, 1L));
    }

    @Test
    void uploadPerfilImage_EmptyFile() {
        MockMultipartFile file = new MockMultipartFile("file", "perfil.png", "image/png", new byte[0]);
        assertThrows(IllegalArgumentException.class, () -> service.uploadPerfilImage(file, 1L));
    }

    @Test
    void uploadPerfilImage_InvalidContentType() {
        MockMultipartFile file = new MockMultipartFile("file", "perfil.png", "application/json", "profile pic".getBytes());
        assertThrows(IllegalArgumentException.class, () -> service.uploadPerfilImage(file, 1L));
    }

    @Test
    void uploadPerfilImage_IOException() throws Exception {
        injectMockContainerClient();
        setupBlobClientMocks();

        MultipartFile fileMock = mock(MultipartFile.class);
        when(fileMock.isEmpty()).thenReturn(false);
        when(fileMock.getContentType()).thenReturn("image/jpeg");
        when(fileMock.getOriginalFilename()).thenReturn("profile.jpeg");
        when(fileMock.getBytes()).thenThrow(new IOException("Simulated IO Exception"));

        assertThrows(IllegalStateException.class, () -> service.uploadPerfilImage(fileMock, 1L));
    }

    // ==========================================
    // uploadEdicionPdf Tests
    // ==========================================

    @Test
    void uploadEdicionPdf_Success() throws Exception {
        injectMockContainerClient();
        setupBlobClientMocks();

        MockMultipartFile file = new MockMultipartFile("file", "revista.pdf", "application/pdf", "pdf data".getBytes());
        String expectedUrl = "https://azure.url/revista-1-edicion-2.pdf";

        when(blockBlobClientMock.getBlobUrl()).thenReturn(expectedUrl);

        String result = service.uploadEdicionPdf(file, 1L, 2);

        assertNotNull(result);
        assertEquals(expectedUrl, result);
        verify(blockBlobClientMock).upload(any(), eq(file.getSize()), eq(true));
        verify(blockBlobClientMock).setHttpHeaders(any(BlobHttpHeaders.class));
    }

    @Test
    void uploadEdicionPdf_NullFile() {
        assertThrows(IllegalArgumentException.class, () -> service.uploadEdicionPdf(null, 1L, 2));
    }

    @Test
    void uploadEdicionPdf_EmptyFile() {
        MockMultipartFile file = new MockMultipartFile("file", "revista.pdf", "application/pdf", new byte[0]);
        assertThrows(IllegalArgumentException.class, () -> service.uploadEdicionPdf(file, 1L, 2));
    }

    @Test
    void uploadEdicionPdf_InvalidContentType() {
        MockMultipartFile file = new MockMultipartFile("file", "revista.pdf", "image/png", "pdf data".getBytes());
        assertThrows(IllegalArgumentException.class, () -> service.uploadEdicionPdf(file, 1L, 2));
    }

    @Test
    void uploadEdicionPdf_IOException() throws Exception {
        injectMockContainerClient();
        setupBlobClientMocks();

        MultipartFile fileMock = mock(MultipartFile.class);
        when(fileMock.isEmpty()).thenReturn(false);
        when(fileMock.getContentType()).thenReturn("application/pdf");
        when(fileMock.getOriginalFilename()).thenReturn("magazine.pdf");
        when(fileMock.getBytes()).thenThrow(new IOException("Simulated IO Exception"));

        assertThrows(IllegalStateException.class, () -> service.uploadEdicionPdf(fileMock, 1L, 2));
    }

    // ==========================================
    // getExtension (Private method tested via upload)
    // ==========================================

    @Test
    void getExtension_NoExtension() throws Exception {
        injectMockContainerClient();
        setupBlobClientMocks();

        MockMultipartFile file = new MockMultipartFile("file", "noextensionfile", "image/png", "test image".getBytes());
        when(blockBlobClientMock.getBlobUrl()).thenReturn("https://azure.url/blob");

        service.uploadPerfilImage(file, 1L);

        // verify that the blob client was called with file ending in .bin
        verify(containerClientMock).getBlobClient(eq("perfil-1-imagen-perfil.bin"));
    }

    @Test
    void getExtension_NullFilename() throws Exception {
        injectMockContainerClient();
        setupBlobClientMocks();

        MockMultipartFile file = new MockMultipartFile("file", null, "image/png", "test image".getBytes());
        when(blockBlobClientMock.getBlobUrl()).thenReturn("https://azure.url/blob");

        service.uploadPerfilImage(file, 1L);

        // verify that the blob client was called with file ending in .bin
        verify(containerClientMock).getBlobClient(eq("perfil-1-imagen-perfil.bin"));
    }

    @Test
    void getExtension_UppercaseExtension() throws Exception {
        injectMockContainerClient();
        setupBlobClientMocks();

        MockMultipartFile file = new MockMultipartFile("file", "photo.PNG", "image/png", "test image".getBytes());
        when(blockBlobClientMock.getBlobUrl()).thenReturn("https://azure.url/blob");

        service.uploadPerfilImage(file, 1L);

        // verify that the extension was converted to lowercase
        verify(containerClientMock).getBlobClient(eq("perfil-1-imagen-perfil.png"));
    }

    // ==========================================
    // getContainerClient Tests (Private method)
    // ==========================================

    @Test
    void getContainerClient_NoConnectionString() throws Exception {
        AzureBlobStorageService incompleteService = new AzureBlobStorageService("", CONTAINER_NAME);
        Method getContainerClientMethod = AzureBlobStorageService.class.getDeclaredMethod("getContainerClient");
        getContainerClientMethod.setAccessible(true);

        try {
            getContainerClientMethod.invoke(incompleteService);
        } catch (Exception e) {
            assertTrue(e.getCause() instanceof IllegalStateException);
            assertEquals("La propiedad azure.storage.connection-string es obligatoria para subir archivos", e.getCause().getMessage());
        }
    }

    @Test
    void getContainerClient_Initialization_ContainerExists() throws Exception {
        Method getContainerClientMethod = AzureBlobStorageService.class.getDeclaredMethod("getContainerClient");
        getContainerClientMethod.setAccessible(true);

        BlobServiceClient mockServiceClient = mock(BlobServiceClient.class);
        BlobContainerClient mockContainerClient = mock(BlobContainerClient.class);
        when(mockContainerClient.exists()).thenReturn(true);

        try (var mockedServiceClientBuilder = Mockito.mockConstruction(BlobServiceClientBuilder.class, (mock, context) -> {
            when(mock.connectionString(anyString())).thenReturn(mock);
            when(mock.buildClient()).thenReturn(mockServiceClient);
        });
             var mockedContainerClientBuilder = Mockito.mockConstruction(BlobContainerClientBuilder.class, (mock, context) -> {
                 when(mock.connectionString(anyString())).thenReturn(mock);
                 when(mock.containerName(anyString())).thenReturn(mock);
                 when(mock.buildClient()).thenReturn(mockContainerClient);
             })) {

            // First call should build and initialize
            BlobContainerClient result1 = (BlobContainerClient) getContainerClientMethod.invoke(service);
            assertNotNull(result1);
            assertEquals(mockContainerClient, result1);

            // Second call should return cached instance immediately
            BlobContainerClient result2 = (BlobContainerClient) getContainerClientMethod.invoke(service);
            assertEquals(result1, result2);

            // Verify builder construction was called only once (size is 1)
            assertEquals(1, mockedServiceClientBuilder.constructed().size());
            assertEquals(1, mockedContainerClientBuilder.constructed().size());

            verify(mockServiceClient, never()).createBlobContainer(anyString());
        }
    }

    @Test
    void getContainerClient_Initialization_ContainerDoesNotExist() throws Exception {
        Method getContainerClientMethod = AzureBlobStorageService.class.getDeclaredMethod("getContainerClient");
        getContainerClientMethod.setAccessible(true);

        BlobServiceClient mockServiceClient = mock(BlobServiceClient.class);
        BlobContainerClient mockContainerClient = mock(BlobContainerClient.class);
        when(mockContainerClient.exists()).thenReturn(false);

        try (var mockedServiceClientBuilder = Mockito.mockConstruction(BlobServiceClientBuilder.class, (mock, context) -> {
            when(mock.connectionString(anyString())).thenReturn(mock);
            when(mock.buildClient()).thenReturn(mockServiceClient);
        });
             var mockedContainerClientBuilder = Mockito.mockConstruction(BlobContainerClientBuilder.class, (mock, context) -> {
                 when(mock.connectionString(anyString())).thenReturn(mock);
                 when(mock.containerName(anyString())).thenReturn(mock);
                 when(mock.buildClient()).thenReturn(mockContainerClient);
             })) {

            BlobContainerClient result = (BlobContainerClient) getContainerClientMethod.invoke(service);
            assertNotNull(result);
            assertEquals(mockContainerClient, result);

            // Should create the container
            verify(mockServiceClient).createBlobContainer(CONTAINER_NAME);
        }
    }
}
