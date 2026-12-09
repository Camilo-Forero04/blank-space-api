package com.blank_space_api.dto;

import com.blank_space_api.model.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record DetallePedidoRequest(
        @Positive(message = "La cantidad debe ser mayor a cero")
        @Max(value = 100, message = "Cantidad máxima: 100")
        int cantidad,

        Long disenioId,   // opcional

        @NotNull(message = "La variante del producto es obligatoria")
        Long productoVarianteId,

        @NotNull(message = "El pedido es obligatorio")
        Long pedidoId) {

    public DetallePedido aEntidad(Disenio disenio, ProductoVariante variante, Pedido pedido, BigDecimal precioUnitario) {
        DetallePedido d = new DetallePedido();
        d.setCantidad(cantidad);
        d.setPrecio_unitario(precioUnitario);
        d.setDisenio(disenio);
        d.setProductoVariante(variante);
        d.setPedido(pedido);
        return d;
    }
}
