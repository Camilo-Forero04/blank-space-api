package com.blank_space_api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record PedidoRequest(
        @NotNull(message = "El usuario es obligatorio")
        Long idUsuario,

        @NotNull(message = "Los datos de envío son obligatorios")
        @Valid
        DetalleEnvioRequest envio) {
}