package com.blank_space_api.dto;

import com.blank_space_api.model.CategoriaDisenio;
import com.blank_space_api.model.Disenio;

import java.util.ArrayList;
import java.util.List;

public record CategoriaDisenioResponse(Long id, String nombre, List<Long> disenios) {

    public static CategoriaDisenioResponse desde(CategoriaDisenio categoriaDisenio) {
        List<Long> ids = new ArrayList<>();
        for (Disenio disenio : categoriaDisenio.getDisenios()) {
            ids.add(disenio.getId());
        }
        return new CategoriaDisenioResponse(categoriaDisenio.getId(), categoriaDisenio.getNombre(), ids);
    }
}