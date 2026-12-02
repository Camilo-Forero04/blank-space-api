package com.blank_space_api.controller;

import com.blank_space_api.dto.ImagenProductoRequest;
import com.blank_space_api.dto.ImagenProductoResponse;
import com.blank_space_api.service.ImagenProductoService;
import java.util.List;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/imagenes-producto")
public class ImagenProductoController {

    private final ImagenProductoService imagenProductoService;

    public ImagenProductoController(ImagenProductoService imagenProductoService) {
        this.imagenProductoService = imagenProductoService;
    }

    @GetMapping
    public List<ImagenProductoResponse> listarImagenes() {
        return imagenProductoService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ImagenProductoResponse> obtenerImagen(@PathVariable Long id) {
        ImagenProductoResponse encontrada = imagenProductoService.obtenerPorId(id);
        return ResponseEntity.ok().body(encontrada);
    }

    @PostMapping
    public ResponseEntity<ImagenProductoResponse> crearImagen(@Valid @RequestBody ImagenProductoRequest nuevaImagen) {
        ImagenProductoResponse creada = imagenProductoService.crear(nuevaImagen);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ImagenProductoResponse> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ImagenProductoRequest request) {
        ImagenProductoResponse actualizada = imagenProductoService.actualizar(id, request);
        return ResponseEntity.ok().body(actualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        imagenProductoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
