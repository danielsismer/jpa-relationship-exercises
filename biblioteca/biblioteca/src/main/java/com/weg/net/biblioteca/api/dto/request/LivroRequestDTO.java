package com.weg.net.biblioteca.api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record LivroRequestDTO (
        @NotBlank String titulo,
        @NotBlank String autor
){
}
