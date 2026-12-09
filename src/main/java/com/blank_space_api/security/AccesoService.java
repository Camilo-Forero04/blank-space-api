package com.blank_space_api.security;

import com.blank_space_api.repository.DetallePedidoRepository;
import com.blank_space_api.repository.PedidoRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component("acceso")
public class AccesoService {

    private final PedidoRepository pedidos;
    private final DetallePedidoRepository detallesPedido;

    public AccesoService(PedidoRepository pedidos, DetallePedidoRepository detallesPedido) {
        this.pedidos = pedidos;
        this.detallesPedido = detallesPedido;
    }

    private boolean esAdmin(Authentication auth) {
        return auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
    }

    public boolean puedeVerPedido(Long id, Authentication auth) {
        return esAdmin(auth) || pedidos.existsByIdAndUsuario_Correo(id, auth.getName());
    }

    public boolean puedeVerDetallePedido(Long id, Authentication auth) {
        return esAdmin(auth) || detallesPedido.existsByIdAndPedido_Usuario_Correo(id, auth.getName());
    }

    public boolean puedeVerDetalleEnvio(Long id, Authentication auth) {
        return esAdmin(auth) || pedidos.existsByDetalleEnvio_IdAndUsuario_Correo(id, auth.getName());
    }
}