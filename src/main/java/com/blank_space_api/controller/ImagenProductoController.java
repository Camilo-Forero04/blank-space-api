package com.blank_space_api.controller;

import com.blank_space_api.dto.ImagenProductoRequest;
import com.blank_space_api.dto.ImagenProductoResponse;
import com.blank_space_api.model.ImagenProducto;
import com.blank_space_api.service.ImagenProductoService;
import java.util.List;
import java.util.concurrent.TimeUnit;

import jakarta.validation.Valid;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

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

    @GetMapping("/{id}/archivo")
    public ResponseEntity<byte[]> obtenerArchivo(@PathVariable Long id) {
        ImagenProducto imagen = imagenProductoService.obtenerArchivoPorId(id);
        MediaType tipo = imagen.getTipoContenido() != null
                ? MediaType.parseMediaType(imagen.getTipoContenido())
                : MediaType.APPLICATION_OCTET_STREAM;
        return ResponseEntity.ok()
                .contentType(tipo)
                .cacheControl(CacheControl.maxAge(1, TimeUnit.DAYS).cachePublic())
                .body(imagen.getDatos());
    }

    @PostMapping
    public ResponseEntity<ImagenProductoResponse> crearImagen(@Valid @RequestBody ImagenProductoRequest nuevaImagen) {
        ImagenProductoResponse creada = imagenProductoService.crear(nuevaImagen);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @PostMapping(value = "/subir", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ImagenProductoResponse> subirImagen(@RequestParam("archivo") MultipartFile archivo) {
        ImagenProductoResponse creada = imagenProductoService.subirArchivo(archivo);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ImagenProductoResponse> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ImagenProductoRequest request) {
        ImagenProductoResponse actualizada = imagenProductoService.actualizar(id, request);
        return ResponseEntity.ok().body(actualizada);
    }

    @PutMapping(value = "/{id}/subir", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ImagenProductoResponse> reemplazarImagen(
            @PathVariable Long id,
            @RequestParam("archivo") MultipartFile archivo) {
        ImagenProductoResponse actualizada = imagenProductoService.reemplazarArchivo(id, archivo);
        return ResponseEntity.ok().body(actualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        imagenProductoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
