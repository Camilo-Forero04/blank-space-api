package com.blank_space_api.dto;

import com.blank_space_api.model.ImagenProducto;

public record ImagenProductoResponse(
        Long id,
        String imagenUrl
) {
    public static ImagenProductoResponse desde(ImagenProducto imagenProducto) {
        return new ImagenProductoResponse(imagenProducto.getId(), imagenProducto.getImagenUrl());
    }
}
