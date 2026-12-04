package com.k4.proyecto_springboot_k4.dto.request;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record DetalleVentaRequestDto(

        @NotNull(message = "La cantidad es obligatoria")
        @Positive(message = "La cantidad debe ser mayor a cero")
        Integer cantidad,

        @NotNull(message = "El subtotal es obligatorio")
        @Positive(message = "El subtotal debe ser mayor a cero")
        BigDecimal subtotal,

        @NotNull(message = "El producto es obligatorio")
        Long productoId,

        @NotNull(message = "La venta es obligatoria")
        Long ventaId

) {}
