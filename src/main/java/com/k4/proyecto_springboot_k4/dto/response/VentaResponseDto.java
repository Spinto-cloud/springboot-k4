
package com.k4.proyecto_springboot_k4.dto.response;

import java.math.BigDecimal;

public record VentaResponseDto(
        Long id,
        BigDecimal total,
        Long cliente,
        BigDecimal vueltos
) {}
