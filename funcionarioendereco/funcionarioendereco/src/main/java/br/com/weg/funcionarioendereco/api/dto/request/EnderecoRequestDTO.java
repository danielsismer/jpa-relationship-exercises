package br.com.weg.funcionarioendereco.api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EnderecoRequestDTO(
    @NotBlank String rua,
    @NotNull Long numero
) {}
