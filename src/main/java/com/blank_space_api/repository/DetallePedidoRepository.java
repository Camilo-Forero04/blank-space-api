package com.blank_space_api.repository;

import com.blank_space_api.model.DetallePedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DetallePedidoRepository extends JpaRepository<DetallePedido, Long> {

    boolean existsByIdAndPedido_Usuario_Correo(Long id, String correo);
}