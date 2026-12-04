package com.k4.proyecto_springboot_k4.auth;

public record LoginRequest(
        String username,
        String password
) {
}