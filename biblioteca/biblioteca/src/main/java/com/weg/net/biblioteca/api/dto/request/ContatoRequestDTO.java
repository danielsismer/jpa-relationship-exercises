package com.weg.net.biblioteca.api.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record ContatoRequestDTO(
        @Email @NotBlank String email,
        @NotBlank String telefone
) {
}
