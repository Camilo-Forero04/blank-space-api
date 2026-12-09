package com.blank_space_api.dto;

import com.blank_space_api.model.CategoriaDisenio;
import com.blank_space_api.model.Disenio;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record DisenioRequest(
        @NotBlank(message = "La imagen es obligatoria")
        @Size(max = 255, message = "La imagen no puede superar los 255 caracteres")
        String imagen,

        @NotNull(message = "La categoría del diseño es obligatoria")
        Long categoriaDisenioId) {

    // El precio adicional lo calcula Disenio segun la categoría, nunca viene del cliente
    public Disenio aEntidad(CategoriaDisenio categoriaDisenio) {
        Disenio disenio = new Disenio();
        disenio.setImagen(imagen.trim());
        disenio.setCategoriaDisenio(categoriaDisenio);
        return disenio;
    }
}