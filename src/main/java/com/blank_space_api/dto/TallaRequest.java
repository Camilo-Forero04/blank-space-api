package com.blank_space_api.dto;

import com.blank_space_api.model.Color;
import com.blank_space_api.model.Talla;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TallaRequest(
        @NotBlank(message = "El nombre de la talla es obligatorio")
        @Size(max = 50, message = "El nombre no puede pasar de 50 caracteres")
        String nombre) {

    public Talla aEntidad() {
        Talla talla = new Talla();
        talla.setNombre(nombre.trim());
        return talla;
    }
}
