package com.blank_space_api.dto;

import com.blank_space_api.model.Disenio;

public record DisenioResponse(Long id, String imagen, int precio_adicional, String categoriaDisenio) {

    public static DisenioResponse desde(Disenio disenio) {
        String categoriaDisenio = null;
        if (disenio.getCategoriaDisenio() != null) {
            categoriaDisenio = disenio.getCategoriaDisenio().getNombre();
        }
        return new DisenioResponse(disenio.getId(), disenio.getImagen(), disenio.getPrecio_adicional(), categoriaDisenio);
    }
}
