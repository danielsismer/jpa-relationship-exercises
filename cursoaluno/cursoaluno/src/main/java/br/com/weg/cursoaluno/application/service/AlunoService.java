package br.com.weg.cursoaluno.application.service;

import br.com.weg.cursoaluno.api.dto.request.AlunoRequestDTO;
import br.com.weg.cursoaluno.api.dto.response.AlunoResponseDTO;
import br.com.weg.cursoaluno.application.mapper.AlunoMapper;
import br.com.weg.cursoaluno.domain.entity.Aluno;
import br.com.weg.cursoaluno.domain.entity.Curso;
import br.com.weg.cursoaluno.domain.exception.AlunoNotFound;
import br.com.weg.cursoaluno.domain.exception.CursoNotFound;
import br.com.weg.cursoaluno.infrastructure.persistence.AlunoRepository;
import br.com.weg.cursoaluno.infrastructure.persistence.CursoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AlunoService {

    private final AlunoMapper mapper;
    private final AlunoRepository repository;
    private final CursoRepository cursoRepository;

    public AlunoResponseDTO save(AlunoRequestDTO alunoRequestDTO) {
        return mapper.toResponse(repository.save(mapper.toEntity(alunoRequestDTO)));
    }

    public AlunoResponseDTO findById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(AlunoNotFound::new);
    }

    public List<AlunoResponseDTO> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public AlunoResponseDTO associar(Long alunoId, Long cursoId) {

        Curso curso = cursoRepository.findById(cursoId)
                .orElseThrow(CursoNotFound::new);

        Aluno aluno = repository.findById(alunoId)
                .orElseThrow(AlunoNotFound::new);

        aluno.getCursos().add(curso);

        return mapper.toResponse(repository.save(aluno));
    }
}
