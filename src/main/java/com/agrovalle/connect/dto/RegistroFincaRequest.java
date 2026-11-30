package com.agrovalle.connect.dto;

import jakarta.validation.constraints.NotBlank;

public record RegistroFincaRequest(
        @NotBlank(message = "El nombre de la finca es obligatorio")
        String nombre,

        @NotBlank(message = "La vereda es obligatoria")
        String vereda,

        @NotBlank(message = "El municipio es obligatorio")
        String municipio
) {
}
