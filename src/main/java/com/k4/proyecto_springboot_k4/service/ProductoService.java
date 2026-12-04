package com.k4.proyecto_springboot_k4.service;

import com.k4.proyecto_springboot_k4.dto.request.ProductoRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.ProductoResponseDto;
import java.math.BigDecimal;
import java.util.List;

public interface ProductoService {

    ProductoResponseDto guardar(ProductoRequestDto dto);

    ProductoResponseDto actualizar(Long id, ProductoRequestDto dto);

    List<ProductoResponseDto> listar();

    ProductoResponseDto buscarPorId(Long id);

    void eliminar(Long id);

    List<ProductoResponseDto> buscarPorPrecioCompra(BigDecimal precio);

    List<ProductoResponseDto> buscarPorFiltro(
            String nombre, BigDecimal precioVenta, String marca);
}
