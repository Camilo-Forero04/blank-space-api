package com.blank_space_api.service;

import com.blank_space_api.dto.ResenaRequest;
import com.blank_space_api.dto.ResenaResponse;
import com.blank_space_api.exceptions.RecursoNoEncontradoException;
import com.blank_space_api.model.Resena;
import com.blank_space_api.model.Usuario;
import com.blank_space_api.repository.ResenaRepository;
import com.blank_space_api.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ResenaService {

    private final ResenaRepository resenaRepository;
    private final UsuarioRepository usuarioRepository;

    public ResenaService(ResenaRepository resenaRepository, UsuarioRepository usuarioRepository) {
        this.resenaRepository = resenaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional(readOnly = true)
    public List<ResenaResponse> listar() {
        return resenaRepository.findAllByOrderByFechaCreacionDesc()
                .stream()
                .map(ResenaResponse::desde)
                .toList();
    }

    @Transactional
    public ResenaResponse crear(ResenaRequest request, String correoUsuario) {
        Usuario usuario = usuarioRepository.findByCorreo(correoUsuario)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado"));

        Resena nueva = new Resena();
        nueva.setUsuario(usuario);
        nueva.setCalificacion(request.calificacion());
        nueva.setComentario(request.comentario().trim());

        return ResenaResponse.desde(resenaRepository.save(nueva));
    }

    @Transactional
    public void eliminar(Long id) {
        if (!resenaRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Reseña no encontrada con id: " + id);
        }
        resenaRepository.deleteById(id);
    }
}
