package com.blank_space_api.service;

import com.blank_space_api.dto.ProductoDestacadoResponse;
import com.blank_space_api.dto.ProductoRequest;
import com.blank_space_api.dto.ProductoResponse;
import com.blank_space_api.exceptions.RecursoNoEncontradoException;
import com.blank_space_api.model.CategoriaPrenda;
import com.blank_space_api.model.Producto;
import com.blank_space_api.model.ProductoVariante;
import com.blank_space_api.repository.CategoriaPrendaRepository;
import com.blank_space_api.repository.DetallePedidoRepository;
import com.blank_space_api.repository.ProductoRepository;
import com.blank_space_api.repository.ProductoVarianteRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaPrendaRepository categoriaRepository;
    private final DetallePedidoRepository detallePedidoRepository;
    private final ProductoVarianteRepository productoVarianteRepository;

    public ProductoService(ProductoRepository productoRepository,
                           CategoriaPrendaRepository categoriaRepository,
                           DetallePedidoRepository detallePedidoRepository,
                           ProductoVarianteRepository productoVarianteRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
        this.detallePedidoRepository = detallePedidoRepository;
        this.productoVarianteRepository = productoVarianteRepository;
    }

    @Transactional(readOnly = true)
    public List<ProductoDestacadoResponse> listarDestacados(int limite) {
        int max = Math.max(1, Math.min(limite, 12));
        List<Object[]> ranking = detallePedidoRepository.obtenerProductosMasPedidos(PageRequest.of(0, max));

        Map<Long, Long> totalesPorProducto = new LinkedHashMap<>();
        for (Object[] fila : ranking) {
            if (fila[0] != null) {
                Long idProd = ((Number) fila[0]).longValue();
                long total = fila[1] != null ? ((Number) fila[1]).longValue() : 0L;
                totalesPorProducto.put(idProd, total);
            }
        }

        List<Producto> seleccionados = new ArrayList<>();
        for (Long idProd : totalesPorProducto.keySet()) {
            productoRepository.findById(idProd).ifPresent(seleccionados::add);
        }

        if (seleccionados.size() < max) {
            for (Producto p : productoRepository.findAll()) {
                if (seleccionados.size() >= max) break;
                if (!totalesPorProducto.containsKey(p.getIdProducto())) {
                    seleccionados.add(p);
                    totalesPorProducto.put(p.getIdProducto(), 0L);
                }
            }
        }

        List<ProductoDestacadoResponse> respuesta = new ArrayList<>();
        for (Producto p : seleccionados) {
            List<ProductoVariante> variantes = productoVarianteRepository.findByProducto_IdProducto(p.getIdProducto());
            String imagenUrl = variantes.stream()
                    .filter(v -> v.getImagenProducto() != null)
                    .map(v -> v.getImagenProducto().resolverUrlPublica())
                    .filter(u -> u != null && !u.isBlank())
                    .findFirst()
                    .orElse(null);

            String categoriaNombre = p.getCategoria() != null ? p.getCategoria().getNombre() : null;
            respuesta.add(new ProductoDestacadoResponse(
                    p.getIdProducto(),
                    p.getNombre(),
                    p.getPrecio(),
                    categoriaNombre,
                    imagenUrl,
                    totalesPorProducto.getOrDefault(p.getIdProducto(), 0L)));
        }
        return respuesta;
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