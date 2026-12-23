package com.blank_space_api.dto;

import com.blank_space_api.model.Resena;
import java.time.LocalDateTime;

public record ResenaResponse(
        Long id,
        String autor,
        int calificacion,
        String comentario,
        LocalDateTime fechaCreacion) {

    public static ResenaResponse desde(Resena resena) {
        String autor = resena.getUsuario() != null ? resena.getUsuario().getNombreCompleto() : "Cliente";
        return new ResenaResponse(
                resena.getId(),
                autor,
                resena.getCalificacion(),
                resena.getComentario(),
                resena.getFechaCreacion());
    }
}
