package com.agrovalle.connect.dto;

public record RegistroResponse(
        Long id,
        String nombre,
        String cedula,
        String correo,
        String rol,
        String municipio,
        String estado
) {
}
