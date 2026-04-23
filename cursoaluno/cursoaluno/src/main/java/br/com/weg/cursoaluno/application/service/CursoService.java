package br.com.weg.cursoaluno.application.service;

import br.com.weg.cursoaluno.api.dto.request.CursoRequestDTO;
import br.com.weg.cursoaluno.api.dto.response.CursoResponseDTO;
import br.com.weg.cursoaluno.application.mapper.CursoMapper;
import br.com.weg.cursoaluno.domain.exception.CursoNotFound;
import br.com.weg.cursoaluno.infrastructure.persistence.CursoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CursoService {

    private final CursoMapper mapper;
    private final CursoRepository repository;

    public CursoResponseDTO save(CursoRequestDTO cursoRequestDTO) {
        return mapper.toResponse(repository.save(mapper.toEntity(cursoRequestDTO)));
    }

    public CursoResponseDTO findById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(CursoNotFound::new);
    }

    public List<CursoResponseDTO> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
}
