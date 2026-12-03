package com.blank_space_api.model;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
public class Disenio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String imagen;
    private int precio_adicional;

    @ManyToOne
    @JoinColumn(name = "categoria_disenio_id")
    private CategoriaDisenio categoriaDisenio;

    public Disenio() {
    }

    public Disenio(Long id, String imagen, int precio_adicional, CategoriaDisenio categoriaDisenio) {
        this.id = id;
        this.imagen = imagen;
        this.precio_adicional = precio_adicional;
        setCategoriaDisenio(categoriaDisenio);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    private void aplicarPrecioPorCategoria() {
        if (this.categoriaDisenio == null || this.categoriaDisenio.getNombre() == null) {
            return;
        }

        switch (this.categoriaDisenio.getNombre()) {
            case "Estampado":
                this.precio_adicional = 10000;
                break;
            case "Bordado":
                this.precio_adicional = 25000;
                break;
        }
    }

    public CategoriaDisenio getCategoriaDisenio() {
        return categoriaDisenio;
    }

    public void setCategoriaDisenio(CategoriaDisenio categoriaDisenio) {
        this.categoriaDisenio = categoriaDisenio;
        aplicarPrecioPorCategoria();
    }

    public int getPrecio_adicional() {
        return this.precio_adicional;
    }

    public void setPrecio_adicional(int precio_adicional) {
        this.precio_adicional = precio_adicional;
        aplicarPrecioPorCategoria();
    }
}
