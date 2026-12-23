package com.blank_space_api.service;

import com.blank_space_api.dto.ImagenProductoRequest;
import com.blank_space_api.dto.ImagenProductoResponse;
import com.blank_space_api.exceptions.ReglaDeNegocioException;
import com.blank_space_api.model.ImagenProducto;
import com.blank_space_api.repository.ImagenProductoRepository;
import java.io.IOException;
import java.util.List;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ImagenProductoService {

    private static final long MAX_BYTES = 5L * 1024L * 1024L;
    private static final Set<String> TIPOS_PERMITIDOS = Set.of(
            "image/png", "image/jpeg", "image/webp", "image/gif");

    private final ImagenProductoRepository imagenProductoRepository;

    public ImagenProductoService(ImagenProductoRepository imagenProductoRepository) {
        this.imagenProductoRepository = imagenProductoRepository;
    }

    @Transactional(readOnly = true)
    public List<ImagenProductoResponse> obtenerTodos() {
        return imagenProductoRepository.findAll()
                .stream()
                .map(ImagenProductoResponse::desde)
                .toList();
    }

    @Transactional(readOnly = true)
    public ImagenProductoResponse obtenerPorId(Long id) {
        ImagenProducto imagen = buscarEntidadPorId(id);
        return ImagenProductoResponse.desde(imagen);
    }

    @Transactional(readOnly = true)
    public ImagenProducto obtenerArchivoPorId(Long id) {
        ImagenProducto imagen = buscarEntidadPorId(id);
        if (!imagen.tieneArchivo()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "La imagen no tiene archivo binario almacenado");
        }
        return imagen;
    }

    @Transactional
    public ImagenProductoResponse crear(ImagenProductoRequest request) {
        ImagenProducto imagenGuardada = imagenProductoRepository.save(request.aEntidad());
        return ImagenProductoResponse.desde(imagenGuardada);
    }

    @Transactional
    public ImagenProductoResponse subirArchivo(MultipartFile archivo) {
        validarArchivo(archivo);
        ImagenProducto nueva = new ImagenProducto();
        nueva.setImagen("pendiente");
        aplicarBytes(nueva, archivo);

        ImagenProducto guardada = imagenProductoRepository.save(nueva);
        guardada.setImagen("/api/imagenes-producto/" + guardada.getId() + "/archivo");
        return ImagenProductoResponse.desde(imagenProductoRepository.save(guardada));
    }

    @Transactional
    public ImagenProductoResponse reemplazarArchivo(Long id, MultipartFile archivo) {
        validarArchivo(archivo);
        ImagenProducto existente = buscarEntidadPorId(id);
        aplicarBytes(existente, archivo);
        existente.setImagen("/api/imagenes-producto/" + existente.getId() + "/archivo");
        return ImagenProductoResponse.desde(imagenProductoRepository.save(existente));
    }

    @Transactional
    public ImagenProductoResponse actualizar(Long id, ImagenProductoRequest request) {
        ImagenProducto imagenExistente = buscarEntidadPorId(id);
        imagenExistente.setImagen(request.imagenUrl().trim());
        return ImagenProductoResponse.desde(imagenProductoRepository.save(imagenExistente));
    }

    @Transactional
    public void eliminar(Long id) {
        ImagenProducto imagenExistente = buscarEntidadPorId(id);
        imagenProductoRepository.delete(imagenExistente);
    }

    private void validarArchivo(MultipartFile archivo) {
        if (archivo == null || archivo.isEmpty()) {
            throw new ReglaDeNegocioException("Debes enviar un archivo de imagen.");
        }
        if (archivo.getSize() > MAX_BYTES) {
            throw new ReglaDeNegocioException("La imagen no puede superar los 5 MB.");
        }
        String tipo = archivo.getContentType();
        if (tipo == null || !TIPOS_PERMITIDOS.contains(tipo.toLowerCase())) {
            throw new ReglaDeNegocioException("Formato no soportado. Usa PNG, JPG o WEBP.");
        }
    }

    private void aplicarBytes(ImagenProducto entidad, MultipartFile archivo) {
        try {
            entidad.setDatos(archivo.getBytes());
            entidad.setTipoContenido(archivo.getContentType());
            String original = archivo.getOriginalFilename();
            entidad.setNombreArchivo(original != null ? original : "imagen");
        } catch (IOException ex) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "No se pudo leer la imagen", ex);
        }
    }

    private ImagenProducto buscarEntidadPorId(Long id) {
        return imagenProductoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, String.format("Imagen de producto con ID %d no encontrada", id)));
    }
}
