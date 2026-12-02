package com.blank_space_api.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class ProductoDTO {
    private Integer idProducto;
    private String nombre;
    private BigDecimal precio;
    private Integer idCategoria;
    private String nombreCategoria;
}