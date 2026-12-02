package com.blank_space_api.model;

import jakarta.persistence.*;

@Entity
@Table(name = "categoria_prenda")
public class CategoriaPrenda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_categoria_prenda")
    private Long idCategoriaPrenda;

    @Column(name = "nombre", nullable = false, unique = true, length = 50)
    private String nombre;

    public CategoriaPrenda(){
    }

    public CategoriaPrenda(String nombre){
        this.nombre = nombre;
    }

    public Long getIdCategoriaPrenda(){
        return idCategoriaPrenda;
    }

    public void setIdCategoriaPrenda(Long idCategoriaPrenda) {
        this.idCategoriaPrenda = idCategoriaPrenda;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
