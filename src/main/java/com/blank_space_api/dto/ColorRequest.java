package com.blank_space_api.dto;

import com.blank_space_api.model.Color;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ColorRequest(
        @NotBlank(message = "El nombre del color es obligatorio")
        @Size(max = 50, message = "El nombre no puede pasar de 50 caracteres")
        String nombre
) {
    public Color aEntidad() {
        Color color = new Color();
        color.setNombre(nombre.trim());
        return color;
    }
}
