package com.agrovalle.connect.dto;

import java.math.BigDecimal;

public record ItemPedidoResponse(
        Long productoId,
        String producto,
        Integer cantidad,
        BigDecimal precioUnitario,
        BigDecimal subtotal
) {
}
