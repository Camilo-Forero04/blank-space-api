package com.blank_space_api.dto;

public class UsuarioResponse {

    private Long id;
    private String nombreCompleto;
    private String correo;
    private String rol;

    public UsuarioResponse(Long id, String nombreCompleto, String correo, String rol) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.correo = correo;
        this.rol = rol;
    }

    public Long getId() { return id; }
    public String getNombreCompleto() { return nombreCompleto; }
    public String getCorreo() { return correo; }
    public String getRol() { return rol; }
}