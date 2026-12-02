package com.blank_space_api.dto;
import com.blank_space_api.model.CategoriaPrenda;
import com.blank_space_api.model.Producto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ProductoRequest(
        @NotBlank(message = "El nombre de producto es obligatorio")
        String nombre,

        @NotNull(message = "El precio es obligatorio")
        @Positive(message = "El precio debe ser mayor a cero")
        BigDecimal precio,

        @NotNull(message = "La categoria es obligatoria")
        Long idCategoria
)
{
    public Producto aEntidad(CategoriaPrenda categoria){
        Producto producto = new Producto();
        producto.setNombre(nombre.trim());
        producto.setPrecio(precio);
        producto.setCategoria(categoria);
        return producto;
    }
}
