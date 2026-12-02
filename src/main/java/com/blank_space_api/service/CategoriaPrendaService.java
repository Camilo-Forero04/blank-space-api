package com.blank_space_api.service;

import com.blank_space_api.dto.CategoriaPrendaDTO;
import com.blank_space_api.model.CategoriaPrenda;
import com.blank_space_api.repository.CategoriaPrendaRepository;
import com.blank_space_api.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoriaPrendaService {

    private final CategoriaPrendaRepository categoriaRepository;
    private final ProductoRepository productoRepository;

    public List<CategoriaPrendaDTO> listarTodas() {
        return categoriaRepository.findAll().stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    public CategoriaPrendaDTO obtenerPorId(Integer id) {
        CategoriaPrenda categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría de prenda no encontrada con id: " + id));
        return convertirADTO(categoria);
    }

    public CategoriaPrendaDTO crear(CategoriaPrendaDTO dto) {
        if (dto.getNombre() == null || dto.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre de la categoría es obligatorio");
        }
        if (categoriaRepository.existsByNombreIgnoreCase(dto.getNombre().trim())) {
            throw new IllegalArgumentException("Ya existe una categoría con el nombre: " + dto.getNombre());
        }

        CategoriaPrenda categoria = new CategoriaPrenda();
        categoria.setNombre(dto.getNombre().trim());
        return convertirADTO(categoriaRepository.save(categoria));
    }

    public CategoriaPrendaDTO actualizar(Integer id, CategoriaPrendaDTO dto) {
        CategoriaPrenda categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría de prenda no encontrada con id: " + id));

        if (dto.getNombre() == null || dto.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre de la categoría es obligatorio");
        }

        String nuevoNombre = dto.getNombre().trim();
        if (!categoria.getNombre().equalsIgnoreCase(nuevoNombre)
                && categoriaRepository.existsByNombreIgnoreCase(nuevoNombre)) {
            throw new IllegalArgumentException("Ya existe otra categoría con el nombre: " + nuevoNombre);
        }

        categoria.setNombre(nuevoNombre);
        return convertirADTO(categoriaRepository.save(categoria));
    }

    public void eliminar(Integer id) {
        if (!categoriaRepository.existsById(id)) {
            throw new RuntimeException("Categoría de prenda no encontrada con id: " + id);
        }
        if (productoRepository.existsByCategoriaIdCategoriaPrenda(id)) {
            throw new IllegalStateException("No se puede eliminar la categoría porque tiene productos asociados");
        }
        categoriaRepository.deleteById(id);
    }

    private CategoriaPrendaDTO convertirADTO(CategoriaPrenda entidad) {
        CategoriaPrendaDTO dto = new CategoriaPrendaDTO();
        dto.setIdCategoriaPrenda(entidad.getIdCategoriaPrenda());
        dto.setNombre(entidad.getNombre());
        return dto;
    }
}
