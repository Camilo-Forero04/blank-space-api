package com.blank_space_api.dto;

import com.blank_space_api.model.EstadoPedido;
import jakarta.validation.constraints.NotNull;

public record CambiarEstadoRequest(
        @NotNull(message = "El estado es obligatorio") EstadoPedido estado) {
}