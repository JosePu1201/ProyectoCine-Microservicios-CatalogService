package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.config;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.security.Key;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@ExtendWith(MockitoExtension.class)
class HeaderAuthInterceptorTest {

    @InjectMocks
    private HeaderAuthInterceptor interceptor;

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private Object handler;

    // Standard HS256 key, Base64-encoded
    private static final String SECRET_KEY = "dGhpcy1pcy1hLXZlcnktc2VjdXJlLWtleS13aGljaC1zaG91bGQtYmUtYXQtbGVhc3QtMjU2LWJpdHMtbG9uZw==";

    private Key getSigningKey() {
        byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(interceptor, "secretKey", SECRET_KEY);
    }

    private String createToken(String subject, Map<String, Object> claims) {
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subject)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // 1 hour
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    @Test
    void preHandle_PublicEndpointAuth_ReturnsTrue() throws Exception {
        when(request.getRequestURI()).thenReturn("/api/v1/auth/login");
        when(request.getMethod()).thenReturn("POST");

        boolean result = interceptor.preHandle(request, response, handler);

        assertTrue(result);
        verifyNoInteractions(response);
    }

    @Test
    void preHandle_PublicEndpointDocumentTypesGet_ReturnsTrue() throws Exception {
        when(request.getRequestURI()).thenReturn("/api/v1/document-types/some-id");
        when(request.getMethod()).thenReturn("GET");

        boolean result = interceptor.preHandle(request, response, handler);

        assertTrue(result);
        verifyNoInteractions(response);
    }

    @Test
    void preHandle_PublicEndpointDocumentTypesPost_RequiresAuth() throws Exception {
        when(request.getRequestURI()).thenReturn("/api/v1/document-types");
        when(request.getMethod()).thenReturn("POST");
        when(request.getHeader("Authorization")).thenReturn(null);

        boolean result = interceptor.preHandle(request, response, handler);

        assertFalse(result);
        verify(response).setStatus(HttpServletResponse.SC_UNAUTHORIZED);
    }

    @Test
    void preHandle_PublicEndpointApiDocs_ReturnsTrue() throws Exception {
        when(request.getRequestURI()).thenReturn("/api/v1/api-docs/swagger-ui.html");
        when(request.getMethod()).thenReturn("GET");

        boolean result = interceptor.preHandle(request, response, handler);

        assertTrue(result);
        verifyNoInteractions(response);
    }

    @Test
    void preHandle_PublicEndpointMoviesFull_ReturnsTrue() throws Exception {
        when(request.getRequestURI()).thenReturn("/api/v1/movies/full/123");
        when(request.getMethod()).thenReturn("GET");

        boolean result = interceptor.preHandle(request, response, handler);

        assertTrue(result);
        verifyNoInteractions(response);
    }

    @Test
    void preHandle_NoAuthHeader_ReturnsFalseAnd401() throws Exception {
        when(request.getRequestURI()).thenReturn("/api/v1/movies");
        when(request.getHeader("Authorization")).thenReturn(null);

        boolean result = interceptor.preHandle(request, response, handler);

        assertFalse(result);
        verify(response).setStatus(HttpServletResponse.SC_UNAUTHORIZED);
    }

    @Test
    void preHandle_InvalidAuthHeaderFormat_ReturnsFalseAnd401() throws Exception {
        when(request.getRequestURI()).thenReturn("/api/v1/movies");
        when(request.getHeader("Authorization")).thenReturn("Basic YWRtaW46YWRtaW4=");

        boolean result = interceptor.preHandle(request, response, handler);

        assertFalse(result);
        verify(response).setStatus(HttpServletResponse.SC_UNAUTHORIZED);
    }

    @Test
    void preHandle_InvalidToken_ReturnsFalseAnd401() throws Exception {
        when(request.getRequestURI()).thenReturn("/api/v1/movies");
        when(request.getHeader("Authorization")).thenReturn("Bearer invalid.token.signature");

        boolean result = interceptor.preHandle(request, response, handler);

        assertFalse(result);
        verify(response).setStatus(HttpServletResponse.SC_UNAUTHORIZED);
    }

    @Test
    void preHandle_ValidServiceToken_SetsAttributesAndReturnsTrue() throws Exception {
        Map<String, Object> claims = Map.of("type", "SERVICE");
        String token = createToken("catalog-service", claims);

        when(request.getRequestURI()).thenReturn("/api/v1/movies");
        when(request.getHeader("Authorization")).thenReturn("Bearer " + token);

        boolean result = interceptor.preHandle(request, response, handler);

        assertTrue(result);
        verify(request).setAttribute("service", "catalog-service");
        verify(request).setAttribute("authType", "SERVICE");
    }

    @Test
    void preHandle_ValidServiceTokenNoSubject_ReturnsFalseAnd401() throws Exception {
        Map<String, Object> claims = Map.of("type", "SERVICE");
        String token = createToken(null, claims);

        when(request.getRequestURI()).thenReturn("/api/v1/movies");
        when(request.getHeader("Authorization")).thenReturn("Bearer " + token);

        boolean result = interceptor.preHandle(request, response, handler);

        assertFalse(result);
        verify(response).setStatus(HttpServletResponse.SC_UNAUTHORIZED);
    }

    @Test
    void preHandle_ValidUserTokenWithMultipleRoles_SetsAttributesAndReturnsTrue() throws Exception {
        Map<String, Object> claims = Map.of(
                "userId", 456L,
                "roles", List.of("ROLE_USER", "ROLE_ADMIN"));
        String token = createToken("user-subject", claims);

        when(request.getRequestURI()).thenReturn("/api/v1/movies");
        when(request.getHeader("Authorization")).thenReturn("Bearer " + token);

        boolean result = interceptor.preHandle(request, response, handler);

        assertTrue(result);
        verify(request).setAttribute("userId", 456L);
        verify(request).setAttribute("roles", List.of("ROLE_USER", "ROLE_ADMIN"));
    }

    @Test
    void preHandle_ValidUserTokenWithSingleRoleString_SetsAttributesAndReturnsTrue() throws Exception {
        Map<String, Object> claims = Map.of(
                "userId", 456L,
                "roles", "ROLE_USER");
        String token = createToken("user-subject", claims);

        when(request.getRequestURI()).thenReturn("/api/v1/movies");
        when(request.getHeader("Authorization")).thenReturn("Bearer " + token);

        boolean result = interceptor.preHandle(request, response, handler);

        assertTrue(result);
        verify(request).setAttribute("userId", 456L);
        verify(request).setAttribute("roles", List.of("ROLE_USER"));
    }
}
