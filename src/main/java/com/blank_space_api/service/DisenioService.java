package com.blank_space_api.service;

import com.blank_space_api.dto.DisenioRequest;
import com.blank_space_api.exceptions.RecursoNoEncontradoException;
import com.blank_space_api.exceptions.ReglaDeNegocioException;
import com.blank_space_api.model.CategoriaDisenio;
import com.blank_space_api.model.Disenio;
import com.blank_space_api.model.Usuario;
import com.blank_space_api.repository.CategoriaDisenioRepository;
import com.blank_space_api.repository.DisenioRepository;
import com.blank_space_api.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DisenioService {

    private final DisenioRepository disenioRepository;
    private final CategoriaDisenioRepository categoriaDisenioRepository;
    private final UsuarioRepository usuarioRepository;

    public DisenioService(DisenioRepository disenioRepository,
                          CategoriaDisenioRepository categoriaDisenioRepository,
                          UsuarioRepository usuarioRepository) {
        this.disenioRepository = disenioRepository;
        this.categoriaDisenioRepository = categoriaDisenioRepository;
        this.usuarioRepository = usuarioRepository;
    }

    // Solo ADMIN,lo restringe el controlador
    @Transactional(readOnly = true)
    public List<Disenio> listar() {
        return disenioRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Disenio> listarMios(String correo) {
        return disenioRepository.findByUsuario_CorreoOrderByIdDesc(correo);
    }

    // 404 si no existe o si es de otro usuario: no revela ids ajenos.
    @Transactional(readOnly = true)
    public Disenio buscarPorId(Long id, String correo, boolean esAdmin) {
        return (esAdmin
                ? disenioRepository.findById(id)
                : disenioRepository.findByIdAndUsuario_Correo(id, correo))
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el diseño con id " + id));
    }

    @Transactional
    public Disenio crear(DisenioRequest request, String correo) {
        Usuario usuario = usuarioRepository.findByCorreo(correo)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado"));

        CategoriaDisenio categoria = categoriaDisenioRepository.findById(request.categoriaDisenioId())
                .orElseThrow(() -> new ReglaDeNegocioException(
                        "No existe la categoria de diseño con id " + request.categoriaDisenioId()));

        Disenio nuevo = request.aEntidad(categoria);   // el precio se fija por categoría
        nuevo.setUsuario(usuario);                      // el dueño sale del token
        return disenioRepository.save(nuevo);
    }
}