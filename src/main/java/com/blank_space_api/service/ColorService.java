package com.blank_space_api.service;

import com.blank_space_api.dto.ColorRequest;
import com.blank_space_api.dto.ColorResponse;
import com.blank_space_api.model.Color;
import com.blank_space_api.repository.ColorRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ColorService {

    private final ColorRepository colorRepository;

    public ColorService(ColorRepository colorRepository) {
        this.colorRepository = colorRepository;
    }

    public List<ColorResponse> obtenerTodos() {
        return colorRepository.findAll()
                .stream()
                .map(ColorResponse::desde)
                .toList();
    }

    public ColorResponse obtenerPorId(Long id) {
        Color color = buscarEntidadPorId(id);
        return ColorResponse.desde(color);
    }

    public ColorResponse crear(ColorRequest request) {
        String nombreLimpio = request.nombre().trim();
        if (colorRepository.existsByNombreIgnoreCase(nombreLimpio)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, String.format("Ya existe un color con el nombre: %s", nombreLimpio));
        }

        Color colorGuardado = colorRepository.save(request.aEntidad());
        return ColorResponse.desde(colorGuardado);
    }

    public ColorResponse actualizar(Long id, ColorRequest request) {
        Color colorExistente = buscarEntidadPorId(id);
        String nombreLimpio = request.nombre().trim();

        if (!colorExistente.getNombre().equalsIgnoreCase(nombreLimpio)
                && colorRepository.existsByNombreIgnoreCase(nombreLimpio)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, String.format("Ya existe otro color con el nombre: %s", nombreLimpio));
        }

        colorExistente.setNombre(nombreLimpio);
        return ColorResponse.desde(colorRepository.save(colorExistente));
    }

    public void eliminar(Long id) {
        Color colorExistente = buscarEntidadPorId(id);
        colorRepository.delete(colorExistente);
    }

    private Color buscarEntidadPorId(Long id) {
        return colorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, String.format("Color con ID %d no encontrado", id)));
    }
}