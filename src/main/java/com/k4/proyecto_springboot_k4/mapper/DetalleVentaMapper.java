package com.k4.proyecto_springboot_k4.mapper;

import com.k4.proyecto_springboot_k4.dto.request.DetalleVentaRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.DetalleVentaResponseDto;
import com.k4.proyecto_springboot_k4.model.DetalleVenta;
import com.k4.proyecto_springboot_k4.model.Producto;
import com.k4.proyecto_springboot_k4.model.Venta;
import org.springframework.stereotype.Component;

@Component
public class DetalleVentaMapper {

    public DetalleVenta dtoToEntity(
            DetalleVentaRequestDto dto,
            Producto producto,
            Venta venta) {

        return new DetalleVenta(
                dto.cantidad(),
                dto.subtotal(),
                producto,
                venta
        );
    }

    public DetalleVentaResponseDto entityToDto(DetalleVenta detalle) {
        return new DetalleVentaResponseDto(
                detalle.getId(),
                detalle.getCantidad(),
                detalle.getSubtotal(),
                detalle.getProducto().getId(),
                detalle.getVenta().getId()
        );
    }

    public void updateEntityFromDto(
            DetalleVentaRequestDto dto,
            DetalleVenta detalle,
            Producto producto,
            Venta venta) {

        detalle.setCantidad(dto.cantidad());
        detalle.setSubtotal(dto.subtotal());
        detalle.setProducto(producto);
        detalle.setVenta(venta);
    }
}
