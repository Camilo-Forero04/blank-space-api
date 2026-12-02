package com.blank_space_api.service;

import com.blank_space_api.dto.ImagenProductoRequest;
import com.blank_space_api.dto.ImagenProductoResponse;
import com.blank_space_api.model.ImagenProducto;
import com.blank_space_api.repository.ImagenProductoRepository;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ImagenProductoService {

    private final ImagenProductoRepository imagenProductoRepository;

    public ImagenProductoService(ImagenProductoRepository imagenProductoRepository) {
        this.imagenProductoRepository = imagenProductoRepository;
    }

    public List<ImagenProductoResponse> obtenerTodos() {
        return imagenProductoRepository.findAll()
                .stream()
                .map(ImagenProductoResponse::desde)
                .toList();
    }

    public ImagenProductoResponse obtenerPorId(Long id) {
        ImagenProducto imagen = buscarEntidadPorId(id);
        return ImagenProductoResponse.desde(imagen);
    }

    public ImagenProductoResponse crear(ImagenProductoRequest request) {
        ImagenProducto imagenGuardada = imagenProductoRepository.save(request.aEntidad());
        return ImagenProductoResponse.desde(imagenGuardada);
    }

    public ImagenProductoResponse actualizar(Long id, ImagenProductoRequest request) {
        ImagenProducto imagenExistente = buscarEntidadPorId(id);
        imagenExistente.setImagen(request.imagenUrl().trim());
        return ImagenProductoResponse.desde(imagenProductoRepository.save(imagenExistente));
    }

    public void eliminar(Long id) {
        ImagenProducto imagenExistente = buscarEntidadPorId(id);
        imagenProductoRepository.delete(imagenExistente);
    }

    private ImagenProducto buscarEntidadPorId(Long id) {
        return imagenProductoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, String.format("Imagen de producto con ID %d no encontrada", id)));
    }
}
