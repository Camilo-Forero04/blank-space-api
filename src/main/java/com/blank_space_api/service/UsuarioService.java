package com.blank_space_api.service;

import com.blank_space_api.dto.LoginRequest;
import com.blank_space_api.dto.RegistroRequest;
import com.blank_space_api.dto.UsuarioResponse;
import com.blank_space_api.exceptions.NoAutorizadaException;
import com.blank_space_api.exceptions.RecursoDuplicadoException;
import com.blank_space_api.exceptions.RecursoNoEncontradoException;
import com.blank_space_api.model.Rol;
import com.blank_space_api.model.Usuario;
import com.blank_space_api.repository.RolRepository;
import com.blank_space_api.repository.UsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, RolRepository rolRepository) {
        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    @Transactional
    public UsuarioResponse registrar(RegistroRequest request) {
        String correo = request.getCorreo().trim().toLowerCase();

        if (usuarioRepository.existsByCorreo(correo)) {
            throw new RecursoDuplicadoException("El correo ya esta registrado");
        }

        Rol rol = rolRepository.findByNombreIgnoreCase("CLIENTE").orElseThrow(() -> new RecursoNoEncontradoException("El rol CLIENTE no existe"));

        Usuario usuario = new Usuario();
        usuario.setNombreCompleto(request.getNombreCompleto().trim());
        usuario.setCorreo(correo);
        usuario.setContrasena(passwordEncoder.encode(request.getContrasena()));
        usuario.setRol(rol);

        return toResponse(usuarioRepository.save(usuario));
    }

    @Transactional(readOnly = true)
    public UsuarioResponse login(LoginRequest request) {
        String correo = request.getCorreo().trim().toLowerCase();

        Usuario usuario = usuarioRepository.findByCorreo(correo)
                .orElseThrow(() -> new NoAutorizadaException("Correo o contraseña incorrectos"));

        if (!passwordEncoder.matches(request.getContrasena(), usuario.getContrasena())) {
            throw new NoAutorizadaException("Correo o contraseña incorrectos");
        }
        return toResponse(usuario);
    }

    @Transactional(readOnly = true)
    public List<UsuarioResponse> listar() {
        return usuarioRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public UsuarioResponse buscarPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario con id " + id + " no encontrado"));
        return toResponse(usuario);
    }

    @Transactional
    public void eliminar(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Usuario con id " + id + " no encontrado");
        }
        usuarioRepository.deleteById(id);
    }

    private UsuarioResponse toResponse(Usuario u) {
        return new UsuarioResponse(u.getId(), u.getNombreCompleto(), u.getCorreo(), u.getRol().getNombre());
    }
}