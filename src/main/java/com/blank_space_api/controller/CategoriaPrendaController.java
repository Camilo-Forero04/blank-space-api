package com.blank_space_api.controller;

import com.blank_space_api.dto.CategoriaPrendaDTO;
import com.blank_space_api.service.CategoriaPrendaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias-prenda")
@RequiredArgsConstructor
public class CategoriaPrendaController {

    private final CategoriaPrendaService categoriaService;

    @GetMapping
    public ResponseEntity<List<CategoriaPrendaDTO>> listar() {
        return ResponseEntity.ok(categoriaService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaPrendaDTO> obtenerPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(categoriaService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<CategoriaPrendaDTO> crear(@RequestBody CategoriaPrendaDTO dto) {
        return new ResponseEntity<>(categoriaService.crear(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaPrendaDTO> actualizar(@PathVariable Integer id, @RequestBody CategoriaPrendaDTO dto) {
        return ResponseEntity.ok(categoriaService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        categoriaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
