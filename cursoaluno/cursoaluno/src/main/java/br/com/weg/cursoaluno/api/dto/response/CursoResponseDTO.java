package br.com.weg.cursoaluno.api.dto.response;

import java.util.List;

public record CursoResponseDTO(
        Long id,
        String nome,
        List<String> alunos_nome
) {
}
