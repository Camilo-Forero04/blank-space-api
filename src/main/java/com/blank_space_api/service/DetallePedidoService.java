package com.blank_space_api.service;

import com.blank_space_api.dto.DetallePedidoRequest;
import com.blank_space_api.exceptions.RecursoNoEncontradoException;
import com.blank_space_api.exceptions.ReglaDeNegocioException;
import com.blank_space_api.model.*;
import com.blank_space_api.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class DetallePedidoService {

    private final DetallePedidoRepository detallePedidoRepository;
    private final DisenioRepository disenioRepository;
    private final ProductoVarianteRepository productoVarianteRepository;
    private final PedidoRepository pedidoRepository;

    public DetallePedidoService(DetallePedidoRepository detallePedidoRepository,
                                DisenioRepository disenioRepository,
                                ProductoVarianteRepository productoVarianteRepository,
                                PedidoRepository pedidoRepository) {
        this.detallePedidoRepository = detallePedidoRepository;
        this.disenioRepository = disenioRepository;
        this.productoVarianteRepository = productoVarianteRepository;
        this.pedidoRepository = pedidoRepository;
    }

    @Transactional(readOnly = true)
    public List<DetallePedido> listar() {
        return detallePedidoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public DetallePedido buscarPorId(Long id) {
        return detallePedidoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el detalle de pedido con id " + id));
    }

    @Transactional
    public DetallePedido crear(DetallePedidoRequest request, String correo, boolean esAdmin) {
        Pedido pedido = pedidoRepository.findById(request.pedidoId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Pedido no encontrado"));

        if (!esAdmin && !pedido.getUsuario().getCorreo().equals(correo)) {
            throw new RecursoNoEncontradoException("Pedido no encontrado");
        }
        return agregarItemAPedido(
                pedido,
                request.productoVarianteId(),
                request.disenioId(),
                request.cantidad(),
                correo,
                esAdmin);
    }

    @Transactional
    public DetallePedido agregarItemAPedido(Pedido pedido,
                                            Long productoVarianteId,
                                            Long disenioId,
                                            int cantidad,
                                            String correo,
                                            boolean esAdmin) {
        if (pedido.getEstado() != EstadoPedido.PENDIENTE) {
            throw new ReglaDeNegocioException("Solo se pueden agregar ítems a pedidos PENDIENTES");
        }

        ProductoVariante variante = productoVarianteRepository.findById(productoVarianteId)
                .orElseThrow(() -> new ReglaDeNegocioException("La variante de producto no existe"));

        int stockActual = variante.getStock() != null ? variante.getStock() : 0;
        if (stockActual < cantidad) {
            throw new ReglaDeNegocioException(
                    "Stock insuficiente para la variante seleccionada. Disponible: " + stockActual);
        }

        Disenio disenio = null;
        if (disenioId != null) {
            disenio = disenioRepository.findById(disenioId)
                    .orElseThrow(() -> new ReglaDeNegocioException("El diseño no existe"));
            // Mismo mensaje si no existe o si no es suyo: no revela ids ajenos.
            if (!esAdmin && !esDuenio(disenio, correo)) {
                throw new ReglaDeNegocioException("El diseño no existe");
            }
        }

        // Precio calculado 100% en el servidor.
        BigDecimal precioUnitario = variante.getProducto().getPrecio();
        if (disenio != null) {
            precioUnitario = precioUnitario.add(BigDecimal.valueOf(disenio.getPrecio_adicional()));
        }
        precioUnitario = precioUnitario.setScale(2, RoundingMode.HALF_UP);

        BigDecimal subtotal = precioUnitario.multiply(BigDecimal.valueOf(cantidad));

        variante.setStock(stockActual - cantidad);
        productoVarianteRepository.save(variante);

        DetallePedido nuevo = new DetallePedido();
        nuevo.setCantidad(cantidad);
        nuevo.setPrecio_unitario(precioUnitario);
        nuevo.setDisenio(disenio);
        nuevo.setProductoVariante(variante);
        nuevo.setPedido(pedido);

        DetallePedido guardado = detallePedidoRepository.save(nuevo);

        pedido.setTotal(pedido.getTotal().add(subtotal));
        return guardado;
    }

    private boolean esDuenio(Disenio disenio, String correo) {
        return disenio.getUsuario() != null && correo.equals(disenio.getUsuario().getCorreo());
    }
}