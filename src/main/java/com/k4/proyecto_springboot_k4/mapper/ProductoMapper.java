package com.k4.proyecto_springboot_k4.mapper;

import com.k4.proyecto_springboot_k4.dto.request.ProductoRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.ProductoResponseDto;
import com.k4.proyecto_springboot_k4.model.Producto;
import org.springframework.stereotype.Component;

@Component
public class ProductoMapper {

    public Producto dtoToEntity(ProductoRequestDto dto) {
        return new Producto(
                dto.nombre(),
                dto.marca(),
                dto.precioCompra(),
                dto.precioVenta(),
                dto.stock()
        );
    }

    public ProductoResponseDto entityToDto(Producto producto) {
        return new ProductoResponseDto(
                producto.getId(),
                producto.getNombre(),
                producto.getMarca(),
                producto.getPrecioCompra(),
                producto.getPrecioVenta(),
                producto.getStock()
        );
    }

    public void updateEntityFromDto(ProductoRequestDto dto, Producto producto) {
        producto.setNombre(dto.nombre());
        producto.setMarca(dto.marca());
        producto.setPrecioCompra(dto.precioCompra());
        producto.setPrecioVenta(dto.precioVenta());
        producto.setStock(dto.stock());
    }
}
