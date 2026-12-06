package com.blank_space_api.service;
import com.blank_space_api.dto.DetalleEnvioRequest;
import com.blank_space_api.dto.DetalleEnvioResponse;
import com.blank_space_api.model.DetalleEnvio;
import com.blank_space_api.repository.DetalleEnvioRepository;
import com.blank_space_api.exceptions.RecursoNoEncontradoException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class DetalleEnvioService {

    private final DetalleEnvioRepository detalleEnvioRepository;

    public DetalleEnvioService(DetalleEnvioRepository detalleEnvioRepository){
      this.detalleEnvioRepository = detalleEnvioRepository;
    }

    public List<DetalleEnvioResponse> listar(){
        List<DetalleEnvio> detalleEnvios = detalleEnvioRepository.findAll();
        List<DetalleEnvioResponse> respuesta = new ArrayList<>();

        for (DetalleEnvio detalleEnvio : detalleEnvios){
            respuesta.add(DetalleEnvioResponse.desde(detalleEnvio));
        }
        return respuesta;
    }

    public DetalleEnvioResponse buscarPorId(Long id){
        Optional<DetalleEnvio> encontrado = detalleEnvioRepository.findById(id);
        if (encontrado.isEmpty()) {
            throw new RecursoNoEncontradoException("No existe detalle de envío con id: " + id);
        }
        return DetalleEnvioResponse.desde(encontrado.get());
    }

    public DetalleEnvioResponse crear(DetalleEnvioRequest datos){
        DetalleEnvio nuevo = datos.aEntidad();
        nuevo.setId(null);
        DetalleEnvio guardado = detalleEnvioRepository.save(nuevo);
        return DetalleEnvioResponse.desde(guardado);
    }

    public DetalleEnvioResponse actualizar(Long id, DetalleEnvioRequest datos){
        Optional<DetalleEnvio> encontrado = detalleEnvioRepository.findById(id);
        if (encontrado.isEmpty()) {
            throw new RecursoNoEncontradoException("No existe detalle de envío con id: " + id);
        }

        DetalleEnvio detalleEnvio = encontrado.get();
        detalleEnvio.setCiudad(datos.ciudad());
        detalleEnvio.setTelefono(datos.telefono());
        detalleEnvio.setBarrio(datos.barrio());
        detalleEnvio.setDireccion(datos.direccion());

        DetalleEnvio actualizado = detalleEnvioRepository.save(detalleEnvio);
        return DetalleEnvioResponse.desde(actualizado);
    }

    public void eliminar(Long id){
        if (!detalleEnvioRepository.existsById(id)){
            throw new RecursoNoEncontradoException("No existe detalle de envío con id: " + id);
        }

        detalleEnvioRepository.deleteById(id);
    }

}
