package br.com.weg.cursoaluno.application.mapper;

import br.com.weg.cursoaluno.api.dto.request.AlunoRequestDTO;
import br.com.weg.cursoaluno.api.dto.response.AlunoResponseDTO;
import br.com.weg.cursoaluno.domain.entity.Aluno;
import br.com.weg.cursoaluno.domain.entity.Curso;
import org.springframework.stereotype.Component;

import java.util.List;

import static java.util.Arrays.stream;

@Component
public class AlunoMapper {

    public Aluno toEntity(AlunoRequestDTO alunoRequestDTO) {
        return new Aluno(
                alunoRequestDTO.nome()
        );
    }

    public AlunoResponseDTO toResponse(Aluno aluno) {

        List<Long> cursos_id = aluno.getCursos() == null ?
                List.of() :
                aluno.getCursos()
                        .stream()
                        .map(Curso::getId)
                        .toList();

        return new AlunoResponseDTO(
                aluno.getId(),
                aluno.getNome(),
                cursos_id
        );

    }
}
