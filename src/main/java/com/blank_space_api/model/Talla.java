package com.blank_space_api.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "talla")
public class Talla {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_talla")
    private Long id;

    @NotBlank(message = "El nombre de la talla es obligatorio")
    @Size(max = 20, message = "La talla no puede superar los 20 caracteres")
    @Column(name = "nombre", nullable = false, unique = true, length = 20)
    private String nombre;

    public Talla() {}

    public Talla(String nombre) {
        this.nombre = nombre;
    }

    public Long getId() {
        return id;
    }

    public void setIdTalla(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
