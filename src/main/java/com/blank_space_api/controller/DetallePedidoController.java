package com.blank_space_api.controller;

import com.blank_space_api.dto.DetallePedidoRequest;
import com.blank_space_api.dto.DetallePedidoResponse;
import com.blank_space_api.model.DetallePedido;
import com.blank_space_api.service.DetallePedidoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/detalle_pedidos")
public class DetallePedidoController {

    private final DetallePedidoService detallePedidoService;

    public DetallePedidoController(DetallePedidoService detallePedidoService) {
        this.detallePedidoService = detallePedidoService;
    }

    @GetMapping
    public List<DetallePedidoResponse> listar() {
        List<DetallePedidoResponse> respuesta = new ArrayList<>();
        for (DetallePedido detallePedido : detallePedidoService.listar()) {
            respuesta.add(DetallePedidoResponse.desde(detallePedido));
        }
        return respuesta;
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetallePedidoResponse> buscarPorId(@PathVariable Long id) {
        DetallePedido encontrado = detallePedidoService.buscarPorId(id);
        return ResponseEntity.ok(DetallePedidoResponse.desde(encontrado));
    }

    @PostMapping
    public ResponseEntity<DetallePedidoResponse> crear(@Valid @RequestBody DetallePedidoRequest request) {
        DetallePedido creado = detallePedidoService.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(DetallePedidoResponse.desde(creado));
    }
}
