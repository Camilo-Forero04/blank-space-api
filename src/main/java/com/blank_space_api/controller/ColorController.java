package com.blank_space_api.controller;


import com.blank_space_api.dto.ColorRequest;
import com.blank_space_api.dto.ColorResponse;
import com.blank_space_api.model.Color;
import com.blank_space_api.service.ColorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/colores")
public class ColorController {

    private final ColorService colorService;

    public ColorController(ColorService colorService) {
        this.colorService = colorService;
    }

    @GetMapping
    public ResponseEntity<List<ColorResponse>> listar() {
        return ResponseEntity.ok(colorService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ColorResponse> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(colorService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<ColorResponse> crear(@Valid @RequestBody ColorRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(colorService.crear(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ColorResponse> actualizar(@PathVariable Long id, @Valid @RequestBody ColorRequest request) {
        return ResponseEntity.ok(colorService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        colorService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
