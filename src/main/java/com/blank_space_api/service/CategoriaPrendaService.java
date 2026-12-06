package com.blank_space_api.service;

import com.blank_space_api.dto.CategoriaPrendaRequest;
import com.blank_space_api.dto.CategoriaPrendaResponse;
import com.blank_space_api.model.CategoriaPrenda;
import com.blank_space_api.repository.CategoriaPrendaRepository;
import com.blank_space_api.exceptions.RecursoNoEncontradoException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaPrendaService {

    private final CategoriaPrendaRepository categoriaRepository;

    public CategoriaPrendaService(CategoriaPrendaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List<CategoriaPrendaResponse> listarTodas() {
        return categoriaRepository.findAll()
                .stream()
                .map(this::convertirAResponse)
                .toList();
    }

    public CategoriaPrendaResponse obtenerPorId(Long id) {
        CategoriaPrenda categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Categoría de prenda no encontrada con id: " + id));
        return convertirAResponse(categoria);
    }

    public CategoriaPrendaResponse crear(CategoriaPrendaRequest datos) {
        String nombreLimpio = datos.nombre().trim();

        if (categoriaRepository.existsByNombreIgnoreCase(nombreLimpio)) {
            throw new IllegalArgumentException("Ya existe una categoría con el nombre: " + nombreLimpio);
        }

        CategoriaPrenda nueva = datos.aEntidad();
        nueva.setNombre(nombreLimpio);
        CategoriaPrenda guardada = categoriaRepository.save(nueva);
        return convertirAResponse(guardada);
    }

    public CategoriaPrendaResponse actualizar(Long id, CategoriaPrendaRequest datos) {
        CategoriaPrenda categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Categoría de prenda no encontrada con id: " + id));

        String nuevoNombre = datos.nombre().trim();

        if (!categoria.getNombre().equalsIgnoreCase(nuevoNombre)
                && categoriaRepository.existsByNombreIgnoreCase(nuevoNombre)) {
            throw new IllegalArgumentException("Ya existe otra categoría con el nombre: " + nuevoNombre);
        }

        categoria.setNombre(nuevoNombre);
        CategoriaPrenda actualizada = categoriaRepository.save(categoria);
        return convertirAResponse(actualizada);
    }

    public void eliminar(Long id) {
        if (!categoriaRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Categoría de prenda no encontrada con id: " + id);
        }
        categoriaRepository.deleteById(id);
    }

    private CategoriaPrendaResponse convertirAResponse(CategoriaPrenda entidad) {
        return new CategoriaPrendaResponse(
                entidad.getIdCategoriaPrenda(),
                entidad.getNombre()
        );
    }
}