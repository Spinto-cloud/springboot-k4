package com.k4.proyecto_springboot_k4.service;

import com.k4.proyecto_springboot_k4.dto.request.VentaRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.VentaResponseDto;

import java.util.List;

public interface VentaService {

    VentaResponseDto guardar(VentaRequestDto dto);

    VentaResponseDto actualizar(Long id, VentaRequestDto dto);

    List<VentaResponseDto> listar();

    VentaResponseDto buscarPorId(Long id);

    void eliminar(Long id);
}
