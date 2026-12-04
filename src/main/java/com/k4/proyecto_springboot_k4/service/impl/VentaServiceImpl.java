package com.k4.proyecto_springboot_k4.service.impl;

import com.k4.proyecto_springboot_k4.dto.request.VentaRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.VentaResponseDto;
import com.k4.proyecto_springboot_k4.mapper.VentaMapper;
import com.k4.proyecto_springboot_k4.model.Venta;
import com.k4.proyecto_springboot_k4.repository.VentaRepository;
import com.k4.proyecto_springboot_k4.service.VentaService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VentaServiceImpl implements VentaService {

    private final VentaRepository repository;
    private final VentaMapper mapper;

    @Override
    public VentaResponseDto guardar(VentaRequestDto dto) {
        Venta venta = mapper.dtoToEntity(dto);
        return mapper.entityToDto(repository.save(venta));
    }

    @Override
    public VentaResponseDto actualizar(Long id, VentaRequestDto dto) {
        Venta venta = repository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Venta no encontrada"));

        mapper.updateEntityFromDto(dto, venta);
        return mapper.entityToDto(repository.save(venta));
    }

    @Override
    public List<VentaResponseDto> listar() {
        return repository.findAll()
                .stream()
                .map(mapper::entityToDto)
                .toList();
    }

    @Override
    public VentaResponseDto buscarPorId(Long id) {
        Venta venta = repository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Venta no encontrada"));

        return mapper.entityToDto(venta);
    }

    @Override
    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Venta no encontrada");
        }

        repository.deleteById(id);
    }
}
