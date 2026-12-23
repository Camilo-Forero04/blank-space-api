package com.blank_space_api.repository;

import com.blank_space_api.model.DetallePedido;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface DetallePedidoRepository extends JpaRepository<DetallePedido, Long> {

    boolean existsByIdAndPedido_Usuario_Correo(Long id, String correo);

    List<DetallePedido> findByPedido_Id(Long pedidoId);

    @Query("""
            SELECT dp.productoVariante.producto.idProducto, SUM(dp.cantidad)
            FROM DetallePedido dp
            WHERE dp.pedido.estado <> com.blank_space_api.model.EstadoPedido.CANCELADO
            GROUP BY dp.productoVariante.producto.idProducto
            ORDER BY SUM(dp.cantidad) DESC
            """)
    List<Object[]> obtenerProductosMasPedidos(Pageable pageable);
}