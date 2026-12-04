package com.k4.proyecto_springboot_k4.mapper;

import com.k4.proyecto_springboot_k4.dto.request.VentaRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.VentaResponseDto;
import com.k4.proyecto_springboot_k4.model.Venta;
import org.springframework.stereotype.Component;

@Component
public class VentaMapper {

    public Venta dtoToEntity(VentaRequestDto dto) {
        return new Venta(
                dto.total(),
                dto.cliente(),
                dto.vueltos()
        );
    }

    public VentaResponseDto entityToDto(Venta venta) {
        return new VentaResponseDto(
                venta.getId(),
                venta.getTotal(),
                venta.getCliente(),
                venta.getVueltos()
        );
    }

    public void updateEntityFromDto(VentaRequestDto dto, Venta venta) {
        venta.setTotal(dto.total());
        venta.setCliente(dto.cliente());
        venta.setVueltos(dto.vueltos());
    }
}
