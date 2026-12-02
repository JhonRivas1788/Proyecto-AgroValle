package com.agrovalle.connect.dto;

import java.math.BigDecimal;

public record OfertaCatalogoResponse(
        Long id,
        String nombre,
        BigDecimal precioUnitario,
        Integer stockDisponible,
        String unidadMedida,
        String categoria,
        String finca,
        String municipio,
        Long agricultorId,
        String agricultor
) {
}