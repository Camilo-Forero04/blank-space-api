package com.blank_space_api.service;

import com.blank_space_api.dto.CategoriaDisenioRequest;
import com.blank_space_api.exceptions.RecursoNoEncontradoException;
import com.blank_space_api.model.CategoriaDisenio;
import com.blank_space_api.repository.CategoriaDisenioRepository;
import com.blank_space_api.repository.DisenioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaDisenioService {

    private final CategoriaDisenioRepository categoriaDisenioRepository;
    private final DisenioRepository disenioRepository;

    public CategoriaDisenioService(CategoriaDisenioRepository categoriaDisenioRepository, DisenioRepository disenioRepository) {
        this.categoriaDisenioRepository = categoriaDisenioRepository;
        this.disenioRepository = disenioRepository;
    }

    public List<CategoriaDisenio> listar() {
        return categoriaDisenioRepository.findAll();
    }

    public CategoriaDisenio buscarPorId(Long id) {
        Optional<CategoriaDisenio> encontrado = categoriaDisenioRepository.findById(id);
        if (encontrado.isEmpty()) {
            throw new RecursoNoEncontradoException("No existe la categoria de diseño con id " + id);
        }
        return encontrado.get();
    }

    public CategoriaDisenio crear(CategoriaDisenioRequest request) {
        CategoriaDisenio nuevo = request.aEntidad();
        return categoriaDisenioRepository.save(nuevo);
    }

    public CategoriaDisenio actualizar(Long id, CategoriaDisenioRequest request) {
        CategoriaDisenio categoriaDisenio = buscarPorId(id);
        categoriaDisenio.setNombre(request.nombre());
        return categoriaDisenioRepository.save(categoriaDisenio);
    }

    public void eliminar(Long id) {
        if (!categoriaDisenioRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No existe la categoria de diseño con id " + id);
        }
        categoriaDisenioRepository.deleteById(id);
    }
}
