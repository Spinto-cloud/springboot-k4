
package com.k4.proyecto_springboot_k4.dto.request;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record VentaRequestDto(

        @NotNull(message = "El total es obligatorio")
        @Positive(message = "El total debe ser mayor a cero")
        BigDecimal total,

        @NotNull(message = "El cliente es obligatorio")
        @Positive(message = "El ID del cliente debe ser positivo")
        Long cliente,

        @NotNull(message = "Los vueltos son obligatorios")
        @PositiveOrZero(message = "Los vueltos no pueden ser negativos")
        BigDecimal vueltos

) {}

