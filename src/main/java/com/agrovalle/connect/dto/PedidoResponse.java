package com.agrovalle.connect.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record PedidoResponse(
        Long id,
        String comprador,
        String municipioDestino,
        BigDecimal costoFlete,
        BigDecimal total,
        String estado,
        LocalDateTime fechaCreacion,
        List<ItemPedidoResponse> items
) {
}
