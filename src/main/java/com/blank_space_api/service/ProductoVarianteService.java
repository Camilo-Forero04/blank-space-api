package com.blank_space_api.service;

import com.blank_space_api.dto.ProductoVarianteRequest;
import com.blank_space_api.dto.ProductoVarianteResponse;
import com.blank_space_api.model.*;
import com.blank_space_api.repository.*;
import com.blank_space_api.repository.TallaRepository;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ProductoVarianteService {

    private final ProductoVarianteRepository productoVarianteRepository;
    private final ProductoRepository productoRepository;
    private final ColorRepository colorRepository;
    private final TallaRepository tallaRepository;
    private final ImagenProductoRepository imagenProductoRepository;

    public ProductoVarianteService(
            ProductoVarianteRepository productoVarianteRepository,
            ProductoRepository productoRepository,
            ColorRepository colorRepository,
            TallaRepository tallaRepository,
            ImagenProductoRepository imagenProductoRepository) {
        this.productoVarianteRepository = productoVarianteRepository;
        this.productoRepository = productoRepository;
        this.colorRepository = colorRepository;
        this.tallaRepository = tallaRepository;
        this.imagenProductoRepository = imagenProductoRepository;
    }


    public List<ProductoVarianteResponse> obtenerTodos() {
        return productoVarianteRepository.findAll()
                .stream()
                .map(ProductoVarianteResponse::desde)
                .toList();
    }


    public List<ProductoVarianteResponse> obtenerPorProducto(Long productoId) {
        if (!productoRepository.existsById(productoId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, String.format("Producto con ID %d no encontrado", productoId));
        }
        return productoVarianteRepository.findByProductoId(productoId)
                .stream()
                .map(ProductoVarianteResponse::desde)
                .toList();
    }

    public ProductoVarianteResponse obtenerPorId(Long id) {
        ProductoVariante variante = buscarEntidadPorId(id);
        return ProductoVarianteResponse.desde(variante);
    }


    public ProductoVarianteResponse crear(ProductoVarianteRequest request) {
        if (productoVarianteRepository.existsByProductoIdAndColorIdAndTallaId(
                request.productoId(), request.colorId(), request.tallaId())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Ya existe una variante con esa combinación de producto, color y talla");
        }

        Producto producto = buscarProducto(request.productoId());
        Color color = buscarColor(request.colorId());
        Talla talla = buscarTalla(request.tallaId());
        ImagenProducto imagen = buscarImagen(request.imagenProductoId());

        ProductoVariante guardada = productoVarianteRepository.save(
                request.aEntidad(producto, color, talla, imagen)
        );
        return ProductoVarianteResponse.desde(guardada);
    }


    public ProductoVarianteResponse actualizar(Long id, ProductoVarianteRequest request) {
        ProductoVariante existente = buscarEntidadPorId(id);

        boolean cambioCombinacion = !existente.getProducto().getIdProducto().equals(request.productoId())
                || !existente.getColor().getId().equals(request.colorId())
                || !existente.getTalla().getId().equals(request.tallaId());

        if (cambioCombinacion && productoVarianteRepository.existsByProductoIdAndColorIdAndTallaId(
                request.productoId(), request.colorId(), request.tallaId())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Ya existe otra variante con esa combinación de producto, color y talla");
        }

        Producto producto = buscarProducto(request.productoId());
        Color color = buscarColor(request.colorId());
        Talla talla = buscarTalla(request.tallaId());
        ImagenProducto imagen = buscarImagen(request.imagenProductoId());

        existente.setStock(request.stock());
        existente.setProducto(producto);
        existente.setColor(color);
        existente.setTalla(talla);
        existente.setImagenProducto(imagen);

        return ProductoVarianteResponse.desde(productoVarianteRepository.save(existente));
    }


    public void eliminar(Long id) {
        ProductoVariante existente = buscarEntidadPorId(id);
        productoVarianteRepository.delete(existente);
    }

    private ProductoVariante buscarEntidadPorId(Long id) {
        return productoVarianteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, String.format("Variante de producto con ID %d no encontrada", id)));
    }

    private Producto buscarProducto(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, String.format("Producto con ID %d no encontrado", id)));
    }

    private Color buscarColor(Long id) {
        return colorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, String.format("Color con ID %d no encontrado", id)));
    }

    private Talla buscarTalla(Long id) {
        return tallaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, String.format("Talla con ID %d no encontrada", id)));
    }

    private ImagenProducto buscarImagen(Long id) {
        return imagenProductoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, String.format("Imagen de producto con ID %d no encontrada", id)));
    }
}
