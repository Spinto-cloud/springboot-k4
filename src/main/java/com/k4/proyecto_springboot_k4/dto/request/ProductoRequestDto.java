
package com.k4.proyecto_springboot_k4.dto.request;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ProductoRequestDto(

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 100, message = "El nombre no puede superar 100 caracteres")
        String nombre,

        @NotBlank(message = "La marca es obligatoria")
        String marca,

        @NotNull(message = "El precio de compra no puede ser nulo")
        @Positive(message = "El precio de compra debe ser mayor a cero")
        @Digits(integer = 10, fraction = 2)
        BigDecimal precioCompra,

        @NotNull(message = "El precio de venta no puede ser nulo")
        @Positive(message = "El precio de venta debe ser mayor a cero")
        @Digits(integer = 10, fraction = 2)
        BigDecimal precioVenta,

        @NotNull(message = "El stock no puede ser nulo")
        @Digits(integer = 5, fraction = 0, message = "No se aceptan stocks de más de 5 dígitos")
        @Max(value = 99999, message = "No se aceptan stocks de más de 5 dígitos")
        @PositiveOrZero(message = "El stock debe ser positivo o cero")
        Integer stock

) {}
