package br.com.weg.pessoadocumento.api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PessoaRequestDTO(
        @NotBlank String nome,
        @NotNull Long documento_id
    ) {

}
