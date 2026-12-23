package com.blank_space_api.dto;

import java.math.BigDecimal;

public record ProductoDestacadoResponse(
        Long idProducto,
        String nombre,
        BigDecimal precio,
        String categoriaNombre,
        String imagenUrl,
        long totalPedidos) {
}
