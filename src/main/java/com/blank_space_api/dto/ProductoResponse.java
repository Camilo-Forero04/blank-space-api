package com.blank_space_api.dto;
import com.blank_space_api.model.Producto;

import java.math.BigDecimal;

public record ProductoResponse(Long idProducto, String nombre, BigDecimal precio, Long idCategoria) {
    public static ProductoResponse desde(Producto producto){
        return new ProductoResponse(
                producto.getIdProducto(),
                producto.getNombre(),
                producto.getPrecio(),
                producto.getCategoria().getIdCategoriaPrenda()
        );
    }

}

