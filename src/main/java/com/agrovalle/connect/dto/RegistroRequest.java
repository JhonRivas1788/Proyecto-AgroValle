package com.agrovalle.connect.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegistroRequest(
        @NotBlank(message = "El nombre es obligatorio")
        String nombre,

        @NotBlank(message = "La cedula es obligatoria")
        @Pattern(regexp = "^[0-9]{6,10}$", message = "La cedula debe contener entre 6 y 10 digitos numericos")
        String cedula,

        @NotBlank(message = "El correo es obligatorio")
        @Email(message = "Formato de correo invalido")
        String correo,

        @NotBlank(message = "La contrasena es obligatoria")
        @Size(min = 8, message = "La contrasena debe tener minimo 8 caracteres")
        String password,

        @NotBlank(message = "El rol es obligatorio (AGRICULTOR o COMPRADOR)")
        String rol,

        @NotBlank(message = "El municipio del Valle del Cauca es obligatorio")
        String municipio
) {
}
