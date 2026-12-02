package com.blank_space_api.service;

import com.blank_space_api.dto.ProductoRequest;
import com.blank_space_api.dto.ProductoResponse;
import com.blank_space_api.exceptions.RecursoNoEncontradoException;
import com.blank_space_api.model.CategoriaPrenda;
import com.blank_space_api.model.Producto;
import com.blank_space_api.repository.CategoriaPrendaRepository;
import com.blank_space_api.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaPrendaRepository categoriaRepository;

    public ProductoService(ProductoRepository productoRepository, CategoriaPrendaRepository categoriaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public List<ProductoResponse> listarTodos() {
        return productoRepository.findAll()
                .stream()
                .map(ProductoResponse::desde)
                .toList();
    }

    public ProductoResponse obtenerPorId(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto no encontrado con id: " + id));
        return ProductoResponse.desde(producto);
    }

    public List<ProductoResponse> listarPorCategoria(Long idCategoria) {
        return productoRepository.findByCategoriaIdCategoriaPrenda(idCategoria)
                .stream()
                .map(ProductoResponse::desde)
                .toList();
    }

    public ProductoResponse crear(ProductoRequest datos) {
        CategoriaPrenda categoria = categoriaRepository.findById(datos.idCategoria())
                .orElseThrow(() -> new RecursoNoEncontradoException("Categoría no encontrada con id: " + datos.idCategoria()));

        Producto nuevo = datos.aEntidad(categoria);
        nuevo.setIdProducto(null);

        Producto guardado = productoRepository.save(nuevo);
        return ProductoResponse.desde(guardado);
    }

    public ProductoResponse actualizar(Long id, ProductoRequest datos) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto no encontrado con id: " + id));

        CategoriaPrenda categoria = categoriaRepository.findById(datos.idCategoria())
                .orElseThrow(() -> new RecursoNoEncontradoException("Categoría no encontrada con id: " + datos.idCategoria()));

        producto.setNombre(datos.nombre().trim());
        producto.setPrecio(datos.precio());
        producto.setCategoria(categoria);

        Producto actualizado = productoRepository.save(producto);
        return ProductoResponse.desde(actualizado);
    }

    public void eliminar(Long id) {
        if (!productoRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Producto no encontrado con id: " + id);
        }
        productoRepository.deleteById(id);
    }
}