package com.agrovalle.connect.event;

import java.math.BigDecimal;

public record CosechaPublicadaEvent(
        Long productoId,
        String nombreProducto,
        String municipio,
        BigDecimal precioUnitario,
        Integer stock
) {
}
