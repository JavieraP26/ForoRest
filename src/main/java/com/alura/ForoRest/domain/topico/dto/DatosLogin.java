package com.alura.ForoRest.domain.topico.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record DatosLogin(
        @Email @NotBlank String email,
        @NotBlank String password
) {
}
