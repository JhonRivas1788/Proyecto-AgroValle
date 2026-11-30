package com.agrovalle.connect.dto;

public record RegistroFincaResponse(
        Long id,
        String nombre,
        String vereda,
        String municipio,
        String agricultor
) {
}
