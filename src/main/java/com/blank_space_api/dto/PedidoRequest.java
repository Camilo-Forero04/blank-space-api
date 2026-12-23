package com.blank_space_api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.List;

public record PedidoRequest(
        @NotNull(message = "Los datos de envío son obligatorios")
        @Valid
        DetalleEnvioRequest envio,

        @Valid
        List<ItemNuevoPedidoRequest> items) {

    public record ItemNuevoPedidoRequest(
            @Positive(message = "La cantidad debe ser mayor a cero")
            @Max(value = 100, message = "Cantidad máxima: 100")
            int cantidad,

            @Positive(message = "El diseño no es válido")
            Long disenioId,

            @NotNull(message = "La variante del producto es obligatoria")
            @Positive(message = "La variante del producto no es válida")
            Long productoVarianteId) {
    }
}