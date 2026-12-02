package com.blank_space_api.dto;
import com.blank_space_api.model.DetalleEnvio;
import jakarta.validation.constraints.NotBlank;

public record DetalleEnvioRequest (
        @NotBlank(message = "La ciudad es obligatoria")
        String ciudad,

        @NotBlank(message = "El teléfono es obligatorio")
        String telefono,

        @NotBlank(message = "El barrio es obligatorio")
        String barrio,

        @NotBlank(message = "La dirección es obligatoria")
        String direccion
){
    public DetalleEnvio aEntidad(){
        DetalleEnvio detalleEnvio = new DetalleEnvio();
        detalleEnvio.setCiudad(ciudad);
        detalleEnvio.setTelefono(telefono);
        detalleEnvio.setBarrio(barrio);
        detalleEnvio.setDireccion(direccion);
        return detalleEnvio;
    }
}
