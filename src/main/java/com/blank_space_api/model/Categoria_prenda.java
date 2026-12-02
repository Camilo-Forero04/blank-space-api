package com.blank_space_api.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "categoria_prenda")
public class CategoriaPrenda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_categoria_prenda")
    private Integer idCategoriaPrenda;

    @Column(name = "nombre", nullable = false, unique = true, length = 50)
    private String nombre;
}
