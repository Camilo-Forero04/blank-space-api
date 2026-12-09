package com.blank_space_api.dto;

import com.blank_space_api.model.DetallePedido;

import java.math.BigDecimal;

public record DetallePedidoResponse(Long id,
                                    int cantidad,
                                    BigDecimal precio_unitario,
                                    BigDecimal subtotal,
                                    Long disenio,
                                    Long productoVariante,
                                    Long pedido) {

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
        BigDecimal precio = detallePedido.getPrecio_unitario();
        BigDecimal subtotal = precio == null
                ? null
                : precio.multiply(BigDecimal.valueOf(detallePedido.getCantidad()));
        return new DetallePedidoResponse(detallePedido.getId(), detallePedido.getCantidad(),
                precio, subtotal, disenio, productoVariante, pedido);
    }
}