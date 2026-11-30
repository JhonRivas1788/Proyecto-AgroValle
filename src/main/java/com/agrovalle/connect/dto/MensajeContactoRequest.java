package com.agrovalle.connect.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MensajeContactoRequest(
        @NotNull(message = "El ID del agricultor es obligatorio")
        Long agricultorId,

        Long productoId,

        @NotBlank(message = "El mensaje no puede estar vacio")
        String mensaje
) {
}
