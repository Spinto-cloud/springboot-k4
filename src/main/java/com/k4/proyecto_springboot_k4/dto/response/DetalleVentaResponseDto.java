package com.k4.proyecto_springboot_k4.dto.response;

import java.math.BigDecimal;

public record DetalleVentaResponseDto(
        Long id,
        Integer cantidad,
        BigDecimal subtotal,
        Long productoId,
        Long ventaId
) {}
