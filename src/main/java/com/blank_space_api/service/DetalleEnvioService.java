package com.blank_space_api.service;

import com.blank_space_api.dto.DetalleEnvioRequest;
import com.blank_space_api.dto.DetalleEnvioResponse;
<<<<<<< Updated upstream
import com.blank_space_api.model.DetalleEnvio;
import com.blank_space_api.repository.DetalleEnvioRepository;
=======
import com.blank_space_api.exceptions.RecursoNoEncontradoException;
import com.blank_space_api.exceptions.ReglaDeNegocioException;
import com.blank_space_api.model.DetalleEnvio;
import com.blank_space_api.model.EstadoPedido;
import com.blank_space_api.model.Pedido;
import com.blank_space_api.repository.DetalleEnvioRepository;
import com.blank_space_api.repository.PedidoRepository;
>>>>>>> Stashed changes
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DetalleEnvioService {

    private final DetalleEnvioRepository detalleEnvioRepository;
    private final PedidoRepository pedidoRepository;

    public DetalleEnvioService(DetalleEnvioRepository detalleEnvioRepository,
                               PedidoRepository pedidoRepository) {
        this.detalleEnvioRepository = detalleEnvioRepository;
        this.pedidoRepository = pedidoRepository;
    }

    // Solo ADMIN (lo restringe el controlador).
    @Transactional(readOnly = true)
    public List<DetalleEnvioResponse> listar() {
        return detalleEnvioRepository.findAll().stream()
                .map(DetalleEnvioResponse::desde)
                .toList();
    }

<<<<<<< Updated upstream
    public DetalleEnvioResponse buscarPorId(Long id){
        Optional<DetalleEnvio> encontrado = detalleEnvioRepository.findById(id);
        //incluir un if con el manejador de errores RecursoNoEncontradoException
        return DetalleEnvioResponse.desde(encontrado.get());
=======
    @Transactional(readOnly = true)
    public DetalleEnvioResponse buscarPorId(Long id) {
        DetalleEnvio encontrado = detalleEnvioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe detalle de envío con id: " + id));
        return DetalleEnvioResponse.desde(encontrado);
>>>>>>> Stashed changes
    }

    @Transactional
    public DetalleEnvioResponse actualizar(Long id, DetalleEnvioRequest datos) {
        DetalleEnvio detalleEnvio = detalleEnvioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe detalle de envío con id: " + id));

<<<<<<< Updated upstream
    public DetalleEnvioResponse actualizar(Long id, DetalleEnvioRequest datos){
        Optional<DetalleEnvio> encontrado = detalleEnvioRepository.findById(id);
        //incluir un if con el manejador de errores RecursoNoEncontradoException
=======
        Pedido pedido = pedidoRepository.findByDetalleEnvio_Id(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe detalle de envío con id: " + id));

        if (pedido.getEstado() != EstadoPedido.PENDIENTE && pedido.getEstado() != EstadoPedido.PAGADO) {
            throw new ReglaDeNegocioException(
                    "El envío no se puede modificar cuando el pedido está " + pedido.getEstado());
        }
>>>>>>> Stashed changes

        detalleEnvio.setCiudad(datos.ciudad().trim());
        detalleEnvio.setTelefono(datos.telefono().trim());
        detalleEnvio.setBarrio(datos.barrio().trim());
        detalleEnvio.setDireccion(datos.direccion().trim());

        return DetalleEnvioResponse.desde(detalleEnvioRepository.save(detalleEnvio));
    }
<<<<<<< Updated upstream

    public void eliminar(Long id){
        //incluir un if con el manejador de errores RecursoNoEncontradoException

        detalleEnvioRepository.deleteById(id);
    }


=======
>>>>>>> Stashed changes
}
