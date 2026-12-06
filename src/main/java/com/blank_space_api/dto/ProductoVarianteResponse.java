package com.blank_space_api.dto;

import com.blank_space_api.model.ProductoVariante;
import com.blank_space_api.model.Producto;

public record ProductoVarianteResponse(
        Long id,
        Integer stock,
        Long productoId,
        String productoNombre,
        Long colorId,
        String colorNombre,
        Long tallaId,
        String tallaNombre,
        Long imagenProductoId,
        String imagenUrl
) {
    public static ProductoVarianteResponse desde(ProductoVariante entidad) {
        return new ProductoVarianteResponse(
                entidad.getId(),
                entidad.getStock(),
                entidad.getProducto().getIdProducto(),
                entidad.getProducto().getNombre(),
                entidad.getColor().getId(),
                entidad.getColor().getNombre(),
                entidad.getTalla().getId(),
                entidad.getTalla().getNombre(),
                entidad.getImagenProducto().getId(),
                entidad.getImagenProducto().getImagenUrl()
        );
    }
}
