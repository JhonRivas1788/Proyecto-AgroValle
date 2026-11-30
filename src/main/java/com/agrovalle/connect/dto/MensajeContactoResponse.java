package com.agrovalle.connect.dto;

import java.time.LocalDateTime;

public record MensajeContactoResponse(
        Long id,
        String comprador,
        String agricultor,
        String producto,
        String mensaje,
        LocalDateTime fechaEnvio
) {
}
