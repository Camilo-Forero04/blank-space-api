package com.blank_space_api.repository;

import com.blank_space_api.model.ProductoVariante;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoVarianteRepository extends JpaRepository<ProductoVariante, Long> {

    boolean existsByProducto_IdProductoAndColorIdAndTallaId(Long productoId, Long colorId, Long tallaId);

    List<ProductoVariante> findByProducto_IdProducto(Long productoId);
}