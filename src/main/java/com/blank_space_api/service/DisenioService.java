package com.blank_space_api.service;

import com.blank_space_api.dto.DisenioRequest;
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

    public Optional<Disenio> buscarPorId(Long id) {
        return disenioRepository.findById(id);
    }

    public Optional<Disenio> crear(DisenioRequest request) {
        Optional<CategoriaDisenio> categoria_disenio = categoriaDisenioRepository.findById(request.categoriaDisenioId());
        if (categoria_disenio.isEmpty()) {
            return Optional.empty();
        }
        Disenio nuevo = request.aEntidad(categoria_disenio.get());
        return Optional.of(disenioRepository.save(nuevo));
    }

    public Optional<Disenio> actualizar(Long id, DisenioRequest request) {
        Optional<Disenio> encontrado = disenioRepository.findById(id);
        Optional<CategoriaDisenio> categoriaDisenio = categoriaDisenioRepository.findById(request.categoriaDisenioId());
        if (encontrado.isEmpty() || categoriaDisenio.isEmpty()) {
            return Optional.empty();
        }
        Disenio disenio = encontrado.get();
        disenio.setImagen(request.imagen());
        disenio.setPrecio_adicional(request.precio_adicional());
        disenio.setCategoriaDisenio(categoriaDisenio.get());
        return Optional.of(disenioRepository.save(disenio));
    }

    public boolean eliminar(Long id) {
        if (!disenioRepository.existsById(id)) {
            return false;
        }
        disenioRepository.deleteById(id);
        return true;
    }
}
