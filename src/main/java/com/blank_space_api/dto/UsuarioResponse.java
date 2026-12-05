package com.blank_space_api.dto;

import com.blank_space_api.model.Rol;
import com.blank_space_api.model.Usuario;

public record UsuarioResponse(Long id, String nombre, String correo, Rol rol) {
    public static UsuarioResponse desde(Usuario usuario) {
        return new UsuarioResponse(usuario.getId(), usuario.getNombreCompleto(), usuario.getCorreo(), usuario.getRol());
    }
}