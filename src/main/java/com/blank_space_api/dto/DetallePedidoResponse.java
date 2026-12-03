package com.blank_space_api.dto;

import com.blank_space_api.model.DetallePedido;

public record DetallePedidoResponse(Long id, int cantidad, int precio_unitario, Long disenio, Long productoVariante, Long pedido) {

    public static DetallePedidoResponse desde(DetallePedido detallePedido) {
        Long disenio = null;
        if (detallePedido.getDisenio() != null) {
            disenio = detallePedido.getDisenio().getId();
        }
        Long productoVariante = null;
        if (detallePedido.getProductoVariante() != null) {
            productoVariante = detallePedido.getProductoVariante().getId();
        }
        Long pedido = null;
        if (detallePedido.getPedido() != null) {
            pedido = detallePedido.getPedido().getId();
        }
        return new DetallePedidoResponse(detallePedido.getId(), detallePedido.getCantidad(), detallePedido.getPrecio_unitario(), disenio, productoVariante, pedido);
    }
}
