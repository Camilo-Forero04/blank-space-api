package com.blank_space_api.service;

import com.blank_space_api.dto.DisenioRequest;
import com.blank_space_api.exceptions.RecursoNoEncontradoException;
import com.blank_space_api.exceptions.ReglaDeNegocioException;
import com.blank_space_api.model.CategoriaDisenio;
import com.blank_space_api.model.Disenio;
import com.blank_space_api.repository.CategoriaDisenioRepository;
import com.blank_space_api.repository.DisenioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DisenioService {

    private final DisenioRepository disenioRepository;
    private final CategoriaDisenioRepository categoriaDisenioRepository;

    public DisenioService(DisenioRepository disenioRepository, CategoriaDisenioRepository categoriaDisenioRepository) {
        this.disenioRepository = disenioRepository;
        this.categoriaDisenioRepository = categoriaDisenioRepository;
    }

    public List<Disenio> listar() {
        return disenioRepository.findAll();
    }

    public Disenio buscarPorId(Long id) {
        Optional<Disenio> encontrado = disenioRepository.findById(id);
        if (encontrado.isEmpty()) {
            throw new RecursoNoEncontradoException("No existe el diseño con id " + id);
        }
        return encontrado.get();
    }

    public Disenio crear(DisenioRequest request) {
        Optional<CategoriaDisenio> categoria_disenio = categoriaDisenioRepository.findById(request.categoriaDisenioId());
        if (categoria_disenio.isEmpty()) {
            throw new ReglaDeNegocioException("No existe la categoria de diseño con id " + request.categoriaDisenioId());
        }
        Disenio nuevo = request.aEntidad(categoria_disenio.get());
        return disenioRepository.save(nuevo);
    }
}
