package com.blank_space_api.service;

import com.blank_space_api.dto.TallaRequest;
import com.blank_space_api.dto.TallaResponse;
import com.blank_space_api.model.Talla;
import com.blank_space_api.repository.TallaRepository;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class TallaService {

    private final TallaRepository tallaRepository;

    public TallaService(TallaRepository tallaRepository) {
        this.tallaRepository = tallaRepository;
    }

    public List<TallaResponse> obtenerTodos() {
        return tallaRepository.findAll()
                .stream()
                .map(TallaResponse::desde)
                .toList();
    }

    public TallaResponse obtenerPorId(Long id) {
        Talla talla = buscarEntidadPorId(id);
        return TallaResponse.desde(talla);
    }

    public TallaResponse crear(TallaRequest request) {
        String nombreLimpio = request.nombre().trim();
        if (tallaRepository.existsByNombreIgnoreCase(nombreLimpio)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, String.format("Ya existe una talla con el nombre: %s", nombreLimpio));
        }

        Talla tallaGuardada = tallaRepository.save(request.aEntidad());
        return TallaResponse.desde(tallaGuardada);
    }

    public TallaResponse actualizar(Long id, TallaRequest request) {
        Talla tallaExistente = buscarEntidadPorId(id);
        String nombreLimpio = request.nombre().trim();

        if (!tallaExistente.getNombre().equalsIgnoreCase(nombreLimpio)
                && tallaRepository.existsByNombreIgnoreCase(nombreLimpio)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, String.format("Ya existe otra talla con el nombre: %s", nombreLimpio));
        }

        tallaExistente.setNombre(nombreLimpio);
        return TallaResponse.desde(tallaRepository.save(tallaExistente));
    }

    public void eliminar(Long id) {
        Talla tallaExistente = buscarEntidadPorId(id);
        tallaRepository.delete(tallaExistente);
    }

    private Talla buscarEntidadPorId(Long id) {
        return tallaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, String.format("Talla con ID %d no encontrada", id)));
    }
}
