package com.blank_space_api.controller;

import com.blank_space_api.dto.TallaRequest;
import com.blank_space_api.dto.TallaResponse;
import com.blank_space_api.service.TallaService;
import java.util.List;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tallas")
public class TallaController {

    private final TallaService tallaService;

    public TallaController(TallaService tallaService) {
        this.tallaService = tallaService;
    }

    @GetMapping
    public List<TallaResponse> listarTallas() {
        return tallaService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TallaResponse> obtenerTalla(@PathVariable Long id) {
        TallaResponse encontrada = tallaService.obtenerPorId(id);
        return ResponseEntity.ok().body(encontrada);
    }

    @PostMapping
    public ResponseEntity<TallaResponse> crearTalla(@Valid @RequestBody TallaRequest nuevaTalla) {
        TallaResponse creada = tallaService.crear(nuevaTalla);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TallaResponse> actualizar(@PathVariable Long id, @Valid @RequestBody TallaRequest request) {
        TallaResponse actualizada = tallaService.actualizar(id, request);
        return ResponseEntity.ok().body(actualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        tallaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
