package com.blank_space_api.dto;

import com.blank_space_api.model.CategoriaDisenio;
import jakarta.validation.constraints.NotBlank;

public record CategoriaDisenioRequest(
        @NotBlank(message = "El nombre de la categoria de diseño es obligatorio")
        String nombre) {

    public CategoriaDisenio aEntidad() {
        CategoriaDisenio categoriaDisenio = new CategoriaDisenio();
        categoriaDisenio.setNombre(nombre);
        return categoriaDisenio;
    }
}
