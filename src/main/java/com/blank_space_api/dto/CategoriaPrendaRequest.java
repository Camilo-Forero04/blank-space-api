package com.blank_space_api.dto;
import com.blank_space_api.model.CategoriaPrenda;
import jakarta.validation.constraints.NotBlank;

public record CategoriaPrendaRequest (
        @NotBlank(message = "El nombre de la categoria es obligatoria")
        String nombre
){
    public CategoriaPrenda aEntidad(){
        CategoriaPrenda categoriaPrenda = new CategoriaPrenda();
        categoriaPrenda.setNombre(nombre);
        return categoriaPrenda;
    }
}
