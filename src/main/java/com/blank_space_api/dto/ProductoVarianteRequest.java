package com.blank_space_api.dto;

import com.blank_space_api.model.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record ProductoVarianteRequest(
        @NotNull(message = "El stock es obligatorio")
        @Min(value = 0, message = "El stock no puede ser negativo")
        Integer stock,

        @NotNull(message = "El ID del producto es obligatorio")
        Long productoId,

        @NotNull(message = "El ID del color es obligatorio")
        Long colorId,

        @NotNull(message = "El ID de la talla es obligatorio")
        Long tallaId,

        @NotNull(message = "El ID de la imagen de producto es obligatorio")
        Long imagenProductoId
) {
    public ProductoVariante aEntidad(Producto producto, Color color, Talla talla, ImagenProducto imagenProducto) {
        ProductoVariante variante = new ProductoVariante();
        variante.setStock(stock);
        variante.setProducto(producto);
        variante.setColor(color);
        variante.setTalla(talla);
        variante.setImagenProducto(imagenProducto);
        return variante;
    }
}
