package br.com.weg.funcionarioendereco.api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record FuncionarioRequestDTO(
    @NotBlank String nome,
    @NotNull EnderecoRequestDTO endereco 
) {}