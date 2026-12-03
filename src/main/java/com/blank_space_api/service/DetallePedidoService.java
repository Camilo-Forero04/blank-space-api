package com.blank_space_api.service;

import com.blank_space_api.dto.DetallePedidoRequest;
import com.blank_space_api.exceptions.RecursoNoEncontradoException;
import com.blank_space_api.exceptions.ReglaDeNegocioException;
import com.blank_space_api.model.*;
import com.blank_space_api.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DetallePedidoService {

    private final DetallePedidoRepository detallePedidoRepository;
    private final DisenioRepository disenioRepository;
    private final ProductoVarianteRepository productoVarianteRepository;
    private final PedidoRepository pedidoRepository;

    public DetallePedidoService(DetallePedidoRepository detallePedidoRepository, DisenioRepository disenioRepository, ProductoVarianteRepository productoVarianteRepository, PedidoRepository pedidoRepository) {
        this.detallePedidoRepository = detallePedidoRepository;
        this.disenioRepository = disenioRepository;
        this.productoVarianteRepository = productoVarianteRepository;
        this.pedidoRepository = pedidoRepository;
    }

    public List<DetallePedido> listar() {
        return detallePedidoRepository.findAll();
    }

    public DetallePedido buscarPorId(Long id) {
        Optional<DetallePedido> encontrado = detallePedidoRepository.findById(id);
        if (encontrado.isEmpty()) {
            throw new RecursoNoEncontradoException("No existe el detalle de pedido con id " + id);
        }
        return encontrado.get();
    }

    public DetallePedido crear(DetallePedidoRequest request) {
        Optional<Disenio> disenio = disenioRepository.findById(request.disenioId());
        if (disenio.isEmpty()) {
            throw new ReglaDeNegocioException("No existe el diseño con id " + request.disenioId());
        }
        Optional<ProductoVariante> productoVariante = productoVarianteRepository.findById(request.productoVarianteId());
        if (productoVariante.isEmpty()) {
            throw new ReglaDeNegocioException("No existe la variante de producto con id " + request.productoVarianteId());
        }
        Optional<Pedido> pedido = pedidoRepository.findById(request.pedidoId());
        if (pedido.isEmpty()) {
            throw new ReglaDeNegocioException("No existe el pedido con id " + request.pedidoId());
        }
        DetallePedido nuevo = request.aEntidad(disenio.get(), productoVariante.get(), pedido.get());
        return detallePedidoRepository.save(nuevo);
    }
}
