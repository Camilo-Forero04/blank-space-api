package com.blank_space_api.controller;

import com.blank_space_api.dto.CategoriaDisenioRequest;
import com.blank_space_api.dto.CategoriaDisenioResponse;
import com.blank_space_api.model.CategoriaDisenio;
import com.blank_space_api.service.CategoriaDisenioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/categorias-diseño")
public class CategoriaDisenioController {

    private final CategoriaDisenioService categoriaDisenioService;

    public CategoriaDisenioController(CategoriaDisenioService categoriaDisenioService) {
        this.categoriaDisenioService = categoriaDisenioService;
    }

    @GetMapping
    public List<CategoriaDisenioResponse> listar() {
        List<CategoriaDisenioResponse> respuesta = new ArrayList<>();
        for (CategoriaDisenio categoriaDisenio : categoriaDisenioService.listar()) {
            respuesta.add(CategoriaDisenioResponse.desde(categoriaDisenio));
        }
        return respuesta;
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaDisenioResponse> buscarPorId(@PathVariable Long id) {
        CategoriaDisenio encontrado = categoriaDisenioService.buscarPorId(id);
        return ResponseEntity.ok(CategoriaDisenioResponse.desde(encontrado));
    }

    @PostMapping
    public ResponseEntity<CategoriaDisenioResponse> crear(@Valid @RequestBody CategoriaDisenioRequest request) {
        CategoriaDisenio creado = categoriaDisenioService.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(CategoriaDisenioResponse.desde(creado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaDisenioResponse> actualizar(@PathVariable Long id, @Valid @RequestBody CategoriaDisenioRequest request) {
        CategoriaDisenio actualizado = categoriaDisenioService.actualizar(id, request);
        return ResponseEntity.ok(CategoriaDisenioResponse.desde(actualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        categoriaDisenioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}