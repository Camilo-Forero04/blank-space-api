package com.blank_space_api.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ResenaRequest(
        @Min(value = 1, message = "La calificación mínima es 1")
        @Max(value = 5, message = "La calificación máxima es 5")
        int calificacion,

        @NotBlank(message = "El comentario es obligatorio")
        @Size(min = 10, max = 400, message = "El comentario debe tener entre 10 y 400 caracteres")
        String comentario) {
}
