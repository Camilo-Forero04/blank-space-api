package com.blank_space_api.controller;

import com.blank_space_api.dto.DisenioRequest;
import com.blank_space_api.dto.DisenioResponse;
import com.blank_space_api.model.Disenio;
import com.blank_space_api.service.DisenioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/diseños")
public class DisenioController {

    private final DisenioService disenioService;

    public DisenioController(DisenioService disenioService) {
        this.disenioService = disenioService;
    }

    @GetMapping
    public List<DisenioResponse> listar() {
        List<DisenioResponse> respuesta = new ArrayList<>();
        for (Disenio disenio : disenioService.listar()) {
            respuesta.add(DisenioResponse.desde(disenio));
        }
        return respuesta;
    }

    @GetMapping("/{id}")
    public ResponseEntity<DisenioResponse> buscarPorId(@PathVariable Long id) {
        Optional<Disenio> encontrado = disenioService.buscarPorId(id);
        if (encontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(DisenioResponse.desde(encontrado.get()));
    }

    @PostMapping
    public ResponseEntity<DisenioResponse> crear(@Valid @RequestBody DisenioRequest request) {
        Optional<Disenio> creado = disenioService.crear(request);
        if (creado.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(DisenioResponse.desde(creado.get()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DisenioResponse> actualizar(@PathVariable Long id, @Valid @RequestBody DisenioRequest request) {
        Optional<Disenio> actualizado = disenioService.actualizar(id, request);
        if (actualizado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(DisenioResponse.desde(actualizado.get()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean eliminado = disenioService.eliminar(id);
        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
