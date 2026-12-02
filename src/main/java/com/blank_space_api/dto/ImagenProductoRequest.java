package com.blank_space_api.dto;

import com.blank_space_api.model.ImagenProducto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ImagenProductoRequest(
        @NotBlank(message = "La URL o ruta de la imagen es obligatoria")
        @Size(max = 500, message = "La URL de la imagen no puede pasar de 500 caracteres")
        String imagenUrl
) {
    public ImagenProducto aEntidad() {
        ImagenProducto entidad = new ImagenProducto();
        entidad.setImagen(imagenUrl.trim());
        return entidad;
    }
}
