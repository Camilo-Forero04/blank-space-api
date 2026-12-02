package com.blank_space_api.dto;
import com.blank_space_api.model.CategoriaPrenda;

public record CategoriaPrendaResponse(Long idCategoriaPrenda, String nombre) {
    public CategoriaPrendaResponse desde(CategoriaPrenda categoriaPrenda){
        return new CategoriaPrendaResponse(
                categoriaPrenda.getIdCategoriaPrenda(),
                categoriaPrenda.getNombre()
        );
    }
}
