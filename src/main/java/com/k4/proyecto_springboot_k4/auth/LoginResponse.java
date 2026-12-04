package com.k4.proyecto_springboot_k4.auth;

public record LoginResponse(
        String token,
        String tokenType
) {
}