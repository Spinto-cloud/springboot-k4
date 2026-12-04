package com.k4.proyecto_springboot_k4.service;

import com.k4.proyecto_springboot_k4.dto.request.DetalleVentaRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.DetalleVentaResponseDto;

import java.util.List;

public interface DetalleVentaService {

    DetalleVentaResponseDto guardar(DetalleVentaRequestDto dto);

    DetalleVentaResponseDto actualizar(Long id, DetalleVentaRequestDto dto);

    List<DetalleVentaResponseDto> listar();

    DetalleVentaResponseDto buscarPorId(Long id);

    void eliminar(Long id);
}
