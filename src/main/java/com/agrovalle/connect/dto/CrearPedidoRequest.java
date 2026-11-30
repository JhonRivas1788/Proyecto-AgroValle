package com.agrovalle.connect.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public record CrearPedidoRequest(
        @NotBlank(message = "El municipio de destino es obligatorio")
        String municipioDestino,

        @NotEmpty(message = "El pedido debe contener al menos un producto")
        @Valid
        List<ItemPedidoRequest> items
) {
}
