package com.blank_space_api.controller;

import com.blank_space_api.dto.CategoriaPrendaRequest;
import com.blank_space_api.dto.CategoriaPrendaResponse;
import com.blank_space_api.service.CategoriaPrendaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias-prenda")
public class CategoriaPrendaController {

    private final CategoriaPrendaService categoriaService;

    public CategoriaPrendaController(CategoriaPrendaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public ResponseEntity<List<CategoriaPrendaResponse>> listar() {
        return ResponseEntity.ok(categoriaService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaPrendaResponse> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(categoriaService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<CategoriaPrendaResponse> crear(@Valid @RequestBody CategoriaPrendaRequest dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(categoriaService.crear(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaPrendaResponse> actualizar(@PathVariable Long id, @Valid @RequestBody CategoriaPrendaRequest dto) {
        return ResponseEntity.ok(categoriaService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        categoriaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}