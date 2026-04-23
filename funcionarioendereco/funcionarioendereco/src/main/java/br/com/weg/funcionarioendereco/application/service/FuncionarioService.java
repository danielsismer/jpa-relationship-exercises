package br.com.weg.funcionarioendereco.application.service;

import org.springframework.stereotype.Service;

import br.com.weg.funcionarioendereco.api.dto.request.FuncionarioRequestDTO;
import br.com.weg.funcionarioendereco.api.dto.response.FuncionarioResponseDTO;
import br.com.weg.funcionarioendereco.application.mapper.FuncionarioMapper;
import br.com.weg.funcionarioendereco.infrastructure.persistence.FuncionarioRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FuncionarioService {

    private final FuncionarioMapper mapper;
    private final FuncionarioRepository repository;

    public FuncionarioResponseDTO save(FuncionarioRequestDTO funcionarioRequestDTO) {
        return mapper.toResponse(repository.save(mapper.toEntity(funcionarioRequestDTO)));
    }

    public FuncionarioResponseDTO findById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow();
    }

}
