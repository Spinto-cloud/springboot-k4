package com.k4.proyecto_springboot_k4.service.impl;

import com.k4.proyecto_springboot_k4.dto.request.ProductoRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.ProductoResponseDto;
import com.k4.proyecto_springboot_k4.mapper.ProductoMapper;
import com.k4.proyecto_springboot_k4.model.Producto;
import com.k4.proyecto_springboot_k4.repository.ProductoRepository;
import com.k4.proyecto_springboot_k4.service.ProductoService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository repository;
    private final ProductoMapper mapper;

    @Override
    public ProductoResponseDto guardar(ProductoRequestDto dto) {
        Producto producto = mapper.dtoToEntity(dto);
        return mapper.entityToDto(repository.save(producto));
    }

    @Override
    public ProductoResponseDto actualizar(Long id, ProductoRequestDto dto) {
        Producto producto = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Producto no encontrado"));

        mapper.updateEntityFromDto(dto, producto);
        return mapper.entityToDto(repository.save(producto));
    }

    @Override
    public List<ProductoResponseDto> listar() {
        return repository.findAll()
                .stream()
                .map(mapper::entityToDto)
                .toList();
    }

    @Override
    public ProductoResponseDto buscarPorId(Long id) {
        Producto producto = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Producto no encontrado"));

        return mapper.entityToDto(producto);
    }

    @Override
    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Producto no encontrado");
        }
        repository.deleteById(id);
    }

    @Override
    public List<ProductoResponseDto> buscarPorPrecioCompra(BigDecimal precio) {
        return repository.findByPrecioCompraGreaterThan(precio)
                .stream()
                .map(mapper::entityToDto)
                .toList();
    }

    @Override
    public List<ProductoResponseDto> buscarPorFiltro(
            String nombre, BigDecimal precioVenta, String marca) {

        return repository.findByNombreAndPrecioVentaGreaterThanAndMarcaIgnoreCase(
                        nombre, precioVenta, marca)
                .stream()
                .map(mapper::entityToDto)
                .toList();
    }
}
