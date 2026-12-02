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
        Disenio encontrado = disenioService.buscarPorId(id);
        return ResponseEntity.ok(DisenioResponse.desde(encontrado));
    }

    @PostMapping
    public ResponseEntity<DisenioResponse> crear(@Valid @RequestBody DisenioRequest request) {
        Disenio creado = disenioService.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(DisenioResponse.desde(creado));
    }
}
