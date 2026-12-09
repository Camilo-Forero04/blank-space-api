package com.blank_space_api.repository;

import com.blank_space_api.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    List<Pedido> findByUsuario_IdOrderByFechaCreacionDesc(Long idUsuario);

    List<Pedido> findByUsuario_CorreoOrderByFechaCreacionDesc(String correo);

    boolean existsByIdAndUsuario_Correo(Long id, String correo);

    boolean existsByDetalleEnvio_IdAndUsuario_Correo(Long idDetalleEnvio, String correo);

    Optional<Pedido> findByDetalleEnvio_Id(Long idDetalleEnvio);
}