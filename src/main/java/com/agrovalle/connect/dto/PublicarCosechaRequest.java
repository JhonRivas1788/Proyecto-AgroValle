package com.agrovalle.connect.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record PublicarCosechaRequest(
        @NotBlank(message = "El nombre del producto es obligatorio")
        String nombre,

        @NotNull(message = "El precio unitario es obligatorio")
        @DecimalMin(value = "1.0", message = "El precio debe ser mayor a 0")
        BigDecimal precioUnitario,

        @NotNull(message = "El stock es obligatorio")
        @Min(value = 1, message = "El stock inicial debe ser al menos 1")
        Integer stockDisponible,

        @NotBlank(message = "La unidad de medida es obligatoria")
        String unidadMedida,

        @NotNull(message = "El ID de la finca es obligatorio")
        Long fincaId,

        @NotBlank(message = "La categoria es obligatoria")
        String categoria
) {
}
