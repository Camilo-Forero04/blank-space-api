package com.blank_space_api.model;

import jakarta.persistence.*;

@Entity
@Table(
        name = "producto_variante",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"id_producto", "id_color", "id_talla"}) //restriccion pa que no haya dos veces la misma combinacion (ej: Camiseta Oversize + Blanco + Talla M)
        }
) // Se ebita una clave primaria compuesta con @EmbeddedId y @MapsId("productoId") en cada atributo con id
public class ProductoVariante {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_producto_variante")
    private Long id;

    @Column(name = "stock", nullable = false)
    private Integer stock;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_producto", nullable = false)
    private Producto producto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_color", nullable = false)
    private Color color;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_talla", nullable = false)
    private Talla talla;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_imagen_producto", nullable = false)
    private ImagenProducto imagenProducto;

    public ProductoVariante() {
    }

    public ProductoVariante(Long id, Integer stock, Producto producto, Color color, Talla talla, ImagenProducto imagenProducto) {
        this.id = id;
        this.stock = stock;
        this.producto = producto;
        this.color = color;
        this.talla = talla;
        this.imagenProducto = imagenProducto;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public Talla getTalla() {
        return talla;
    }

    public void setTalla(Talla talla) {
        this.talla = talla;
    }

    public ImagenProducto getImagenProducto() {
        return imagenProducto;
    }

    public void setImagenProducto(ImagenProducto imagenProducto) {
        this.imagenProducto = imagenProducto;
    }
}
