package com.blank_space_api.controller;

import com.blank_space_api.dto.LoginRequest;
import com.blank_space_api.dto.RegistroRequest;
import com.blank_space_api.dto.TokenResponse;
import com.blank_space_api.dto.UsuarioResponse;
import com.blank_space_api.model.Usuario;
import com.blank_space_api.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;
import com.blank_space_api.dto.OlvideContrasenaRequest;
import com.blank_space_api.dto.RestablecerContrasenaRequest;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Cuentas", description = "Crear una cuenta e iniciar sesión")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService){
        this.authService = authService;
    }

    @PostMapping("/registro")
    @Operation(summary = "Crea una cuenta de cliente")
    public ResponseEntity<UsuarioResponse> registrar(@Valid @RequestBody RegistroRequest request){
        Usuario creado = authService.registrar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(UsuarioResponse.desde(creado));
    }

    @PostMapping("/login")
    @Operation(summary = "Inicia sesión y devuelve un token")
    public ResponseEntity<TokenResponse> login(@Valid @RequestBody LoginRequest request){
        String token = authService.login(request);
        return ResponseEntity.ok(new TokenResponse(token));
    }

    @PostMapping("/olvide-contrasena")
    public ResponseEntity<?> olvideContrasena(@Valid @RequestBody OlvideContrasenaRequest req) {
        authService.solicitarRecuperacion(req.correo());
        return ResponseEntity.ok(Map.of("mensaje", "Si el correo existe, enviamos un código."));
    }

    @PostMapping("/restablecer-contrasena")
    public ResponseEntity<?> restablecerContrasena(@Valid @RequestBody RestablecerContrasenaRequest req) {
        authService.restablecerContrasena(req.correo(), req.codigo(), req.nuevaContrasena());
        return ResponseEntity.ok(Map.of("mensaje", "Contraseña actualizada correctamente."));
    }
}
