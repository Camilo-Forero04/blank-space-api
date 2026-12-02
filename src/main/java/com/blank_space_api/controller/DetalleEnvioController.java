package com.blank_space_api.controller;
import com.blank_space_api.dto.DetalleEnvioRequest;
import com.blank_space_api.dto.DetalleEnvioResponse;
import com.blank_space_api.service.DetalleEnvioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detalleenvio")
public class DetalleEnvioController {

    private final DetalleEnvioService detalleEnvioService;

    public DetalleEnvioController(DetalleEnvioService detalleEnvioService){
        this.detalleEnvioService = detalleEnvioService;
    }

    @GetMapping
    public List<DetalleEnvioResponse> listar(){
        return detalleEnvioService.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetalleEnvioResponse> buscarPorId(@PathVariable Long id){
        DetalleEnvioResponse detalleEnvio = detalleEnvioService.buscarPorId(id);
        return ResponseEntity.ok(detalleEnvio);
    }

    @PostMapping
    public ResponseEntity<DetalleEnvioResponse> crear(@Valid @RequestBody DetalleEnvioRequest datos){
        DetalleEnvioResponse creado = detalleEnvioService.crear(datos);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DetalleEnvioResponse> actualizar
            (@PathVariable Long id, @Valid @RequestBody DetalleEnvioRequest datos){

        DetalleEnvioResponse actualizado = detalleEnvioService.actualizar(id, datos);
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        detalleEnvioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
