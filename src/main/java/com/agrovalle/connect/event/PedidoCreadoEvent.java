package com.agrovalle.connect.event;

import java.math.BigDecimal;

public record PedidoCreadoEvent(
        Long pedidoId,
        String correoComprador,
        String municipioDestino,
        BigDecimal costoFlete,
        BigDecimal total
) {
}
