package com.blank_space_api.repository;

import com.blank_space_api.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer> {
    List<Producto> findByCategoriaIdCategoriaPrenda(Integer idCategoriaPrenda);
    boolean existsByCategoriaIdCategoriaPrenda(Integer idCategoriaPrenda);
}
