package com.blank_space_api.dto;

import com.blank_space_api.model.Talla;

public record TallaResponse(Long id, String nombre) {

    public static TallaResponse desde(Talla talla) {
        return new TallaResponse(talla.getId(), talla.getNombre());
    }
}
