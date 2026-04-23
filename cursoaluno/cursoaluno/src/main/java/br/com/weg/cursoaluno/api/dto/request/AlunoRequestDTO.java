package br.com.weg.cursoaluno.api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AlunoRequestDTO (
        @NotBlank String nome
){
}
