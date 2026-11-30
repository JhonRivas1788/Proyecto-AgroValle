package com.agrovalle.connect.dto;

import java.math.BigDecimal;

public record PromedioPrecioResponse(
        String producto,
        BigDecimal precioPromedio,
        Long ofertasActivas
) {
}
