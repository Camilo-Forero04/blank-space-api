package com.blank_space_api.controller;

import com.blank_space_api.dto.CambiarEstadoRequest;
import com.blank_space_api.dto.ItemPedidoResponse;
import com.blank_space_api.dto.PedidoRequest;
import com.blank_space_api.dto.PedidoResponse;
import com.blank_space_api.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping
    public ResponseEntity<PedidoResponse> crear(@Valid @RequestBody PedidoRequest request, Authentication auth) {
        boolean esAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(pedidoService.crear(request, auth.getName(), esAdmin));
    }

    @GetMapping("/{id}")
    @PreAuthorize("@acceso.puedeVerPedido(#id, authentication)")
    public ResponseEntity<PedidoResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(pedidoService.buscarPorId(id));
    }

    @GetMapping("/{id}/detalles")
    @PreAuthorize("@acceso.puedeVerPedido(#id, authentication)")
    public ResponseEntity<List<ItemPedidoResponse>> listarDetalles(@PathVariable Long id) {
        return ResponseEntity.ok(pedidoService.listarDetalles(id));
    }

    @GetMapping("/mios")
    public ResponseEntity<List<PedidoResponse>> listarMios(Authentication auth) {
        return ResponseEntity.ok(pedidoService.listarPorCorreo(auth.getName()));
    }

    @GetMapping("/usuario/{idUsuario}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<PedidoResponse>> listarPorUsuario(@PathVariable Long idUsuario) {
        return ResponseEntity.ok(pedidoService.listarPorUsuario(idUsuario));
    }

    @PutMapping("/{id}/estado")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PedidoResponse> cambiarEstado(@PathVariable Long id,
                                                        @Valid @RequestBody CambiarEstadoRequest request) {
        return ResponseEntity.ok(pedidoService.cambiarEstado(id, request.estado()));
    }

    @GetMapping
    public ResponseEntity<List<PedidoResponse>> listarTodos() {
        return ResponseEntity.ok(pedidoService.listarTodos());
    }
}