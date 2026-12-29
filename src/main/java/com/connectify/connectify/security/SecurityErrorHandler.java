package com.connectify.connectify.security;

import java.io.IOException;
import java.time.Instant;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class SecurityErrorHandler
        implements AuthenticationEntryPoint, AccessDeniedHandler {

    @Override
    public void commence(
            HttpServletRequest request,
            HttpServletResponse response,
            AuthenticationException authException)
            throws IOException {

        writeError(
            request,
            response,
            HttpStatus.UNAUTHORIZED,
            "Authentication required or invalid token"
        );
    }

    @Override
    public void handle(
            HttpServletRequest request,
            HttpServletResponse response,
            AccessDeniedException accessDeniedException)
            throws IOException {

        writeError(
            request,
            response,
            HttpStatus.FORBIDDEN,
            "Access denied"
        );
    }

    private void writeError(
            HttpServletRequest request,
            HttpServletResponse response,
            HttpStatus status,
            String message)
            throws IOException {

        response.setStatus(status.value());
        response.setContentType(
            MediaType.APPLICATION_JSON_VALUE
        );
        response.setCharacterEncoding("UTF-8");

        String path = request.getRequestURI()
                .replace("\\", "\\\\")
                .replace("\"", "\\\"");

        String json = String.format(
            """
            {
                "timestamp": "%s",
                "status": %d,
                "error": "%s",
                "message": "%s",
                "path": "%s",
                "validationErrors": null
            }
            """,
            Instant.now(),
            status.value(),
            status.getReasonPhrase(),
            message,
            path
        );

        response.getWriter().write(json);
    }
}