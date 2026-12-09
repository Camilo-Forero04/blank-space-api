package com.blank_space_api.controller;

import com.blank_space_api.dto.DetalleEnvioRequest;
import com.blank_space_api.dto.DetalleEnvioResponse;
import com.blank_space_api.service.DetalleEnvioService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detalleenvio")
public class DetalleEnvioController {

    private final DetalleEnvioService detalleEnvioService;

    public DetalleEnvioController(DetalleEnvioService detalleEnvioService) {
        this.detalleEnvioService = detalleEnvioService;
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<DetalleEnvioResponse> listar() {
        return detalleEnvioService.listar();
    }

    @GetMapping("/{id}")
    @PreAuthorize("@acceso.puedeVerDetalleEnvio(#id, authentication)")
    public ResponseEntity<DetalleEnvioResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(detalleEnvioService.buscarPorId(id));
    }

    // Sin POST ni DELETE: el envío se crea junto con el pedido (POST /api/pedidos).

    @PutMapping("/{id}")
    @PreAuthorize("@acceso.puedeVerDetalleEnvio(#id, authentication)")
    public ResponseEntity<DetalleEnvioResponse> actualizar(@PathVariable Long id,
                                                           @Valid @RequestBody DetalleEnvioRequest datos) {
        return ResponseEntity.ok(detalleEnvioService.actualizar(id, datos));
    }
}