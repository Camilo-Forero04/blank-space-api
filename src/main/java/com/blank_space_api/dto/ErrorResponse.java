package com.blank_space_api.dto;

import java.time.LocalDateTime;
import java.util.Map;

public record ErrorResponse(
        LocalDateTime timestamp,
        int status,
        String error,
        String message,
        String path,
        Map<String, String> campos) {

    // para errores normales
    public ErrorResponse(int status, String error, String message, String path) {
        this(LocalDateTime.now(), status, error, message, path, null);
    }

    // para errores de validacion
    public ErrorResponse(int status, String error, String message, String path,Map<String, String> campos) {
        this(LocalDateTime.now(), status, error, message, path, campos);
    }
}