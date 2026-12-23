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

    @Basic(fetch = FetchType.LAZY)
    @Column(name = "datos", columnDefinition = "bytea")
    private byte[] datos;

    @Column(name = "tipo_contenido", length = 100)
    private String tipoContenido;

    @Column(name = "nombre_archivo", length = 255)
    private String nombreArchivo;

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

    public byte[] getDatos() {
        return datos;
    }

    public void setDatos(byte[] datos) {
        this.datos = datos;
    }

    public String getTipoContenido() {
        return tipoContenido;
    }

    public void setTipoContenido(String tipoContenido) {
        this.tipoContenido = tipoContenido;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public boolean tieneArchivo() {
        return datos != null && datos.length > 0;
    }

    public String resolverUrlPublica() {
        if (imagenUrl != null && !imagenUrl.isBlank()) {
            return imagenUrl;
        }
        if (id != null && tieneArchivo()) {
            return "/api/imagenes-producto/" + id + "/archivo";
        }
        return null;
    }
}
