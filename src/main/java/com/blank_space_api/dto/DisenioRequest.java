package com.blank_space_api.dto;

import com.blank_space_api.model.CategoriaDisenio;
import com.blank_space_api.model.Disenio;
import jakarta.validation.constraints.NotNull;

public record DisenioRequest(
        String imagen,

        int precio_adicional,

        @NotNull(message = "La categoría del diseño es obligatoria")
        Long categoriaDisenioId) {

    public Disenio aEntidad(CategoriaDisenio categoriaDisenio) {
        Disenio disenio = new Disenio();
        disenio.setImagen(imagen);
        disenio.setPrecio_adicional(precio_adicional);
        disenio.setCategoriaDisenio(categoriaDisenio);
        return disenio;
    }
}
