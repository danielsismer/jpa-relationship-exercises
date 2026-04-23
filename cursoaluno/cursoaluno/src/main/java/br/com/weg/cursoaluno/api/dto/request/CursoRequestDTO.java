package br.com.weg.cursoaluno.api.dto.request;

import jakarta.validation.constraints.NotBlank;

public record CursoRequestDTO(
        @NotBlank String nome
) {
}
