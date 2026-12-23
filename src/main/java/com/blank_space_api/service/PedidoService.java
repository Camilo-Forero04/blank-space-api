package com.blank_space_api.service;

import com.blank_space_api.dto.ItemPedidoResponse;
import com.blank_space_api.dto.PedidoRequest;
import com.blank_space_api.dto.PedidoResponse;
import com.blank_space_api.exceptions.RecursoNoEncontradoException;
import com.blank_space_api.exceptions.ReglaDeNegocioException;
import com.blank_space_api.model.DetalleEnvio;
import com.blank_space_api.model.DetallePedido;
import com.blank_space_api.model.EstadoPedido;
import com.blank_space_api.model.Pedido;
import com.blank_space_api.model.ProductoVariante;
import com.blank_space_api.model.Usuario;
import com.blank_space_api.repository.DetallePedidoRepository;
import com.blank_space_api.repository.PedidoRepository;
import com.blank_space_api.repository.UsuarioRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class PedidoService {

    private static final BigDecimal COSTO_ENVIO = new BigDecimal("10000.00");

    private final PedidoRepository pedidoRepository;
    private final UsuarioRepository usuarioRepository;
    private final DetallePedidoRepository detallePedidoRepository;
    private final DetallePedidoService detallePedidoService;

    public PedidoService(PedidoRepository pedidoRepository,
                         UsuarioRepository usuarioRepository,
                         DetallePedidoRepository detallePedidoRepository,
                         DetallePedidoService detallePedidoService) {
        this.pedidoRepository = pedidoRepository;
        this.usuarioRepository = usuarioRepository;
        this.detallePedidoRepository = detallePedidoRepository;
        this.detallePedidoService = detallePedidoService;
    }

    @Transactional
    public PedidoResponse crear(PedidoRequest request, String correo, boolean esAdmin) {
        Usuario usuario = usuarioRepository.findByCorreo(correo)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado"));

        DetalleEnvio envio = new DetalleEnvio();
        envio.setCiudad(request.envio().ciudad().trim());
        envio.setTelefono(request.envio().telefono().trim());
        envio.setBarrio(request.envio().barrio().trim());
        envio.setDireccion(request.envio().direccion().trim());

        Pedido pedido = new Pedido();
        pedido.setUsuario(usuario);
        pedido.setDetalleEnvio(envio);
        pedido.setEstado(EstadoPedido.PENDIENTE);
        pedido.setTotal(COSTO_ENVIO);

        Pedido guardado = pedidoRepository.save(pedido);

        if (request.items() != null && !request.items().isEmpty()) {
            for (PedidoRequest.ItemNuevoPedidoRequest item : request.items()) {
                detallePedidoService.agregarItemAPedido(
                        guardado,
                        item.productoVarianteId(),
                        item.disenioId(),
                        item.cantidad(),
                        correo,
                        esAdmin);
            }
        }

        return toResponse(guardado);
    }

    @Transactional(readOnly = true)
    public List<PedidoResponse> listarPorUsuario(Long idUsuario) {
        return pedidoRepository.findByUsuario_IdOrderByFechaCreacionDesc(idUsuario)
                .stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public PedidoResponse buscarPorId(Long id) {
        return toResponse(obtener(id));
    }

    @Transactional(readOnly = true)
    public List<PedidoResponse> listarPorCorreo(String correo) {
        return pedidoRepository.findByUsuario_CorreoOrderByFechaCreacionDesc(correo)
                .stream().map(this::toResponse).toList();
    }

    @Transactional
    public PedidoResponse cambiarEstado(Long id, EstadoPedido nuevoEstado) {
        Pedido pedido = obtener(id);

        if (pedido.getEstado() == EstadoPedido.CANCELADO || pedido.getEstado() == EstadoPedido.ENTREGADO) {
            throw new ReglaDeNegocioException(
                    "No se puede modificar un pedido " + pedido.getEstado());
        }

        if (nuevoEstado == EstadoPedido.CANCELADO) {
            List<DetallePedido> detalles = detallePedidoRepository.findByPedido_Id(id);
            for (DetallePedido detalle : detalles) {
                ProductoVariante variante = detalle.getProductoVariante();
                if (variante != null) {
                    int stockActual = variante.getStock() != null ? variante.getStock() : 0;
                    variante.setStock(stockActual + detalle.getCantidad());
                }
            }
        }

        pedido.setEstado(nuevoEstado);
        return toResponse(pedido);
    }

    private Pedido obtener(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Pedido con id " + id + " no encontrado"));
    }

    private PedidoResponse toResponse(Pedido p) {
        DetalleEnvio e = p.getDetalleEnvio();
        return new PedidoResponse(
                p.getId(),
                p.getFechaCreacion(),
                p.getEstado(),
                p.getTotal(),
                p.getUsuario().getId(),
                p.getUsuario().getNombreCompleto(),
                new PedidoResponse.EnvioResponse(e.getCiudad(), e.getTelefono(), e.getBarrio(), e.getDireccion()));
    }

    @Transactional(readOnly = true)
    public List<PedidoResponse> listarTodos() {
        return pedidoRepository.findAll(Sort.by(Sort.Direction.DESC, "fechaCreacion"))
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ItemPedidoResponse> listarDetalles(Long idPedido) {
        obtener(idPedido);
        return detallePedidoRepository.findByPedido_Id(idPedido)
                .stream()
                .map(ItemPedidoResponse::desde)
                .toList();
    }
}