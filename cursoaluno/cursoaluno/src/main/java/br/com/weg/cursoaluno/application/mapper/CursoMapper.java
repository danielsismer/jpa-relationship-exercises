package br.com.weg.cursoaluno.application.mapper;

import br.com.weg.cursoaluno.api.dto.request.CursoRequestDTO;
import br.com.weg.cursoaluno.api.dto.response.CursoResponseDTO;
import br.com.weg.cursoaluno.domain.entity.Aluno;
import br.com.weg.cursoaluno.domain.entity.Curso;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CursoMapper {

    public Curso toEntity(CursoRequestDTO cursoRequestDTO) {
        return new Curso(
                cursoRequestDTO.nome()
        );
    }

    public CursoResponseDTO toResponse(Curso curso) {
        List<String> alunos_nome = curso.getAlunos() == null
                ? List.of()
                : curso.getAlunos()
                    .stream()
                    .map(Aluno::getNome)
                    .toList();

        return new CursoResponseDTO(
                curso.getId(),
                curso.getNome(),
                alunos_nome
        );
    }
}
