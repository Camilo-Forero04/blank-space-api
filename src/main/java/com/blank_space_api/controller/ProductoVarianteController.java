package com.blank_space_api.controller;

import com.blank_space_api.dto.ProductoVarianteRequest;
import com.blank_space_api.dto.ProductoVarianteResponse;
import com.blank_space_api.service.ProductoVarianteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos-variantes")
public class ProductoVarianteController {

    private final ProductoVarianteService productoVarianteService;

    public ProductoVarianteController(ProductoVarianteService productoVarianteService) {
        this.productoVarianteService = productoVarianteService;
    }

    @GetMapping
    public List<ProductoVarianteResponse> listarVariantes() {
        return productoVarianteService.obtenerTodos();
    }

    @GetMapping("/producto/{productoId}")
    public List<ProductoVarianteResponse> listarPorProducto(@PathVariable Long productoId) {
        return productoVarianteService.obtenerPorProducto(productoId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoVarianteResponse> obtenerVariante(@PathVariable Long id) {
        ProductoVarianteResponse encontrada = productoVarianteService.obtenerPorId(id);
        return ResponseEntity.ok().body(encontrada);
    }

    @PostMapping
    public ResponseEntity<ProductoVarianteResponse> crearVariante(
            @Valid @RequestBody ProductoVarianteRequest nuevaVariante) {
        ProductoVarianteResponse creada = productoVarianteService.crear(nuevaVariante);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoVarianteResponse> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ProductoVarianteRequest request) {
        ProductoVarianteResponse actualizada = productoVarianteService.actualizar(id, request);
        return ResponseEntity.ok().body(actualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        productoVarianteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
