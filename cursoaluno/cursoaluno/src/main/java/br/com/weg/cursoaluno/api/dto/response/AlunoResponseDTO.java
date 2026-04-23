package br.com.weg.cursoaluno.api.dto.response;

import java.util.List;

public record AlunoResponseDTO(
        Long id,
        String nome,
        List<Long> cursos_id
) {
}
