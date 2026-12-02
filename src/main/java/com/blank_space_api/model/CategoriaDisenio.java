package com.blank_space_api.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "categorias_disenio")
public class CategoriaDisenio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;

    @OneToMany(mappedBy = "categoriaDisenio")
    private List<Disenio> disenios = new ArrayList<>();

    public CategoriaDisenio() {
    }

    public Long getId() {
        return id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public List<Disenio> getDisenios() {
        return disenios;
    }
}