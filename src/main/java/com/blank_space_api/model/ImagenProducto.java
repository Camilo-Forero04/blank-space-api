package com.blank_space_api.model;

import jakarta.persistence.*;

@Entity
@Table(name = "imagen_producto")
public class ImagenProducto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_imagen_producto")
    private Long id;

    @Column(name = "imagen", nullable = false, length = 500)
    private String imagenUrl;

    public ImagenProducto() {
    }

    public ImagenProducto(Long id, String imagenUrl) {
        this.id = id;
        this.imagenUrl = imagenUrl;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getImagenUrl() {
        return imagenUrl;
    }

    public void setImagen(String imagenUrl) {
        this.imagenUrl = imagenUrl;
    }
}
