package com.blank_space_api.dto;

import com.blank_space_api.model.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record DetallePedidoRequest(
        @Positive(message = "La cantidad debe ser mayor a cero")
        int cantidad,

        @Positive(message = "El precio unitario debe ser mayor a cero")
        int precio_unitario,

        Long disenioId,

        @NotNull(message = "La variante del producto es obligatoria")
        Long productoVarianteId,

        @NotNull(message = "El pedido es obligatorio")
        Long pedidoId) {

    public DetallePedido aEntidad(Disenio disenio, ProductoVariante productoVariante, Pedido pedido) {
        DetallePedido detallePedido = new DetallePedido();
        detallePedido.setCantidad(cantidad);
        detallePedido.setPrecio_unitario(precio_unitario);
        detallePedido.setDisenio(disenio);
        detallePedido.setProductoVariante(productoVariante);
        detallePedido.setPedido(pedido);
        return detallePedido;
    }
}

