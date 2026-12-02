package com.blank_space_api.dto;

import com.blank_space_api.model.EstadoPedido;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PedidoResponse(
        Long id,
        LocalDateTime fechaCreacion,
        EstadoPedido estado,
        BigDecimal total,
        Long idUsuario,
        String nombreUsuario,
        EnvioResponse envio) {

    public record EnvioResponse(String ciudad, String telefono, String barrio, String direccion) {
    }
}