package com.k4.proyecto_springboot_k4.service.impl;

import com.k4.proyecto_springboot_k4.dto.request.DetalleVentaRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.DetalleVentaResponseDto;
import com.k4.proyecto_springboot_k4.mapper.DetalleVentaMapper;
import com.k4.proyecto_springboot_k4.model.DetalleVenta;
import com.k4.proyecto_springboot_k4.model.Producto;
import com.k4.proyecto_springboot_k4.model.Venta;
import com.k4.proyecto_springboot_k4.repository.DetalleVentaRepository;
import com.k4.proyecto_springboot_k4.repository.ProductoRepository;
import com.k4.proyecto_springboot_k4.repository.VentaRepository;
import com.k4.proyecto_springboot_k4.service.DetalleVentaService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DetalleVentaServiceImpl implements DetalleVentaService {

    private final DetalleVentaRepository repository;
    private final ProductoRepository productoRepository;
    private final VentaRepository ventaRepository;
    private final DetalleVentaMapper mapper;

    @Override
    public DetalleVentaResponseDto guardar(DetalleVentaRequestDto dto) {

        Producto producto = productoRepository.findById(dto.productoId())
                .orElseThrow(() ->
                        new EntityNotFoundException("Producto no encontrado"));

        Venta venta = ventaRepository.findById(dto.ventaId())
                .orElseThrow(() ->
                        new EntityNotFoundException("Venta no encontrada"));

        DetalleVenta detalle = mapper.dtoToEntity(dto, producto, venta);

        return mapper.entityToDto(repository.save(detalle));
    }

    @Override
    public DetalleVentaResponseDto actualizar(Long id, DetalleVentaRequestDto dto) {

        DetalleVenta detalle = repository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Detalle no encontrado"));

        Producto producto = productoRepository.findById(dto.productoId())
                .orElseThrow(() ->
                        new EntityNotFoundException("Producto no encontrado"));

        Venta venta = ventaRepository.findById(dto.ventaId())
                .orElseThrow(() ->
                        new EntityNotFoundException("Venta no encontrada"));

        mapper.updateEntityFromDto(dto, detalle, producto, venta);

        return mapper.entityToDto(repository.save(detalle));
    }

    @Override
    public List<DetalleVentaResponseDto> listar() {
        return repository.findAll()
                .stream()
                .map(mapper::entityToDto)
                .toList();
    }

    @Override
    public DetalleVentaResponseDto buscarPorId(Long id) {

        DetalleVenta detalle = repository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Detalle no encontrado"));

        return mapper.entityToDto(detalle);
    }

    @Override
    public void eliminar(Long id) {

        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Detalle no encontrado");
        }

        repository.deleteById(id);
    }
}
