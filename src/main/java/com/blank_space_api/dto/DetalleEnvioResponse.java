package com.blank_space_api.dto;
import com.blank_space_api.model.DetalleEnvio;

public record DetalleEnvioResponse(Long id, String ciudad, String telefono, String barrio, String direccion) {
    public static DetalleEnvioResponse desde (DetalleEnvio detalleEnvio){
        return new DetalleEnvioResponse(
                detalleEnvio.getId(),
                detalleEnvio.getCiudad(),
                detalleEnvio.getTelefono(),
                detalleEnvio.getBarrio(),
                detalleEnvio.getDireccion()
        );
    }
}
