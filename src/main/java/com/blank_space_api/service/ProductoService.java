package com.blank_space_api.service;

import com.blank_space_api.dto.ProductoDTO;
import com.blank_space_api.model.CategoriaPrenda;
import com.blank_space_api.model.Producto;
import com.blank_space_api.repository.CategoriaPrendaRepository;
import com.blank_space_api.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaPrendaRepository categoriaRepository;

    public List<ProductoDTO> listarTodos() {
        return productoRepository.findAll().stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    public ProductoDTO obtenerPorId(Integer id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con id: " + id));
        return convertirADTO(producto);
    }

    public List<ProductoDTO> listarPorCategoria(Integer idCategoria) {
        return productoRepository.findByCategoriaIdCategoriaPrenda(idCategoria).stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    public ProductoDTO crear(ProductoDTO dto) {
        validarDatosProducto(dto);
        CategoriaPrenda categoria = categoriaRepository.findById(dto.getIdCategoria())
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada con id: " + dto.getIdCategoria()));

        Producto producto = new Producto();
        producto.setNombre(dto.getNombre().trim());
        producto.setPrecio(dto.getPrecio());
        producto.setCategoria(categoria);

        return convertirADTO(productoRepository.save(producto));
    }

    public ProductoDTO actualizar(Integer id, ProductoDTO dto) {
        validarDatosProducto(dto);
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con id: " + id));
        CategoriaPrenda categoria = categoriaRepository.findById(dto.getIdCategoria())
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada con id: " + dto.getIdCategoria()));

        producto.setNombre(dto.getNombre().trim());
        producto.setPrecio(dto.getPrecio());
        producto.setCategoria(categoria);

        return convertirADTO(productoRepository.save(producto));
    }

    public void eliminar(Integer id) {
        if (!productoRepository.existsById(id)) {
            throw new RuntimeException("Producto no encontrado con id: " + id);
        }
        productoRepository.deleteById(id);
    }

    private void validarDatosProducto(ProductoDTO dto) {
        if (dto.getNombre() == null || dto.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre del producto es obligatorio");
        }
        if (dto.getPrecio() == null || dto.getPrecio().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El precio del producto debe ser mayor o igual a 0");
        }
        if (dto.getIdCategoria() == null) {
            throw new IllegalArgumentException("El idCategoria es obligatorio");
        }
    }

    private ProductoDTO convertirADTO(Producto entidad) {
        ProductoDTO dto = new ProductoDTO();
        dto.setIdProducto(entidad.getIdProducto());
        dto.setNombre(entidad.getNombre());
        dto.setPrecio(entidad.getPrecio());
        dto.setIdCategoria(entidad.getCategoria().getIdCategoriaPrenda());
        dto.setNombreCategoria(entidad.getCategoria().getNombre());
        return dto;
    }
}

