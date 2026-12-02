package com.blank_space_api.dto;

import com.blank_space_api.model.Color;

public record ColorResponse(Long id, String nombre) {

    public static ColorResponse desde(Color color) {
        return new ColorResponse(color.getId(), color.getNombre());
    }
}
