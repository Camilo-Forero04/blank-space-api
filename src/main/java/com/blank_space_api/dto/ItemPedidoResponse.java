package com.blank_space_api.dto;

import com.blank_space_api.model.DetallePedido;
import com.blank_space_api.model.Disenio;
import com.blank_space_api.model.ImagenProducto;
import com.blank_space_api.model.Producto;
import com.blank_space_api.model.ProductoVariante;

import java.math.BigDecimal;

public record ItemPedidoResponse(
        Long id,
        int cantidad,
        BigDecimal precioUnitario,
        BigDecimal subtotal,
        Long productoId,
        String productoNombre,
        String productoImagen,
        String talla,
        String color,
        DisenioItemResponse disenio) {

    public record DisenioItemResponse(
            Long id,
            String imagen,
            String categoriaDisenio,
            int precioAdicional) {
    }

    public static ItemPedidoResponse desde(DetallePedido detalle) {
        ProductoVariante pv = detalle.getProductoVariante();
        Producto prod = pv != null ? pv.getProducto() : null;
        ImagenProducto img = pv != null ? pv.getImagenProducto() : null;

        Long productoId = prod != null ? prod.getIdProducto() : null;
        String productoNombre = prod != null ? prod.getNombre() : "Producto";
        String productoImagen = img != null ? img.resolverUrlPublica() : null;
        String talla = (pv != null && pv.getTalla() != null) ? pv.getTalla().getNombre() : null;
        String color = (pv != null && pv.getColor() != null) ? pv.getColor().getNombre() : null;

        DisenioItemResponse disenioResp = null;
        Disenio d = detalle.getDisenio();
        if (d != null) {
            String catDisenio = d.getCategoriaDisenio() != null ? d.getCategoriaDisenio().getNombre() : null;
            disenioResp = new DisenioItemResponse(
                    d.getId(),
                    d.getImagen(),
                    catDisenio,
                    d.getPrecio_adicional());
        }

        BigDecimal precio = detalle.getPrecio_unitario();
        BigDecimal subtotal = precio == null
                ? null
                : precio.multiply(BigDecimal.valueOf(detalle.getCantidad()));

        return new ItemPedidoResponse(
                detalle.getId(),
                detalle.getCantidad(),
                precio,
                subtotal,
                productoId,
                productoNombre,
                productoImagen,
                talla,
                color,
                disenioResp);
    }
}
