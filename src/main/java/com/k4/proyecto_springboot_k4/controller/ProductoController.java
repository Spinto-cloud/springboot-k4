package com.k4.proyecto_springboot_k4.controller;

import com.k4.proyecto_springboot_k4.dto.request.ProductoRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.ProductoResponseDto;
import com.k4.proyecto_springboot_k4.service.ProductoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin(origins = "*")

@RestController
@RequestMapping("/api/producto")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService productoService;

    @PostMapping
    public ResponseEntity<ProductoResponseDto> guardar(
            @Valid @RequestBody ProductoRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(productoService.guardar(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponseDto> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ProductoRequestDto dto) {
        return ResponseEntity.ok(productoService.actualizar(id, dto));
    }

    @GetMapping
    public ResponseEntity<List<ProductoResponseDto>> listar() {
        return ResponseEntity.ok(productoService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponseDto> buscarPorId(
            @PathVariable Long id) {
        return ResponseEntity.ok(productoService.buscarPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        productoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/precioCompra")
    public ResponseEntity<List<ProductoResponseDto>> buscarPorPrecioCompra(
            @RequestParam BigDecimal precio) {
        return ResponseEntity.ok(
                productoService.buscarPorPrecioCompra(precio));
    }

    @GetMapping("/filtroVariado")
    public ResponseEntity<List<ProductoResponseDto>> buscarPorFiltro(
            @RequestParam String nombre,
            @RequestParam BigDecimal precioVenta,
            @RequestParam String marca) {
        return ResponseEntity.ok(
                productoService.buscarPorFiltro(nombre, precioVenta, marca));
    }
}
