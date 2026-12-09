package com.blank_space_api.controller;

import com.blank_space_api.dto.DisenioRequest;
import com.blank_space_api.dto.DisenioResponse;
import com.blank_space_api.model.Disenio;
import com.blank_space_api.service.DisenioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/diseños")
public class DisenioController {

    private final DisenioService disenioService;

    public DisenioController(DisenioService disenioService) {
        this.disenioService = disenioService;
    }

    private boolean esAdmin(Authentication auth) {
        return auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<DisenioResponse> listar() {
        return disenioService.listar().stream().map(DisenioResponse::desde).toList();
    }

    @GetMapping("/mios")
    public List<DisenioResponse> listarMios(Authentication auth) {
        return disenioService.listarMios(auth.getName()).stream().map(DisenioResponse::desde).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DisenioResponse> buscarPorId(@PathVariable Long id, Authentication auth) {
        Disenio encontrado = disenioService.buscarPorId(id, auth.getName(), esAdmin(auth));
        return ResponseEntity.ok(DisenioResponse.desde(encontrado));
    }

    @PostMapping
    public ResponseEntity<DisenioResponse> crear(@Valid @RequestBody DisenioRequest request,
                                                 Authentication auth) {
        Disenio creado = disenioService.crear(request, auth.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(DisenioResponse.desde(creado));
    }
}
