package br.com.weg.pessoadocumento.application.service;

import org.springframework.stereotype.Service;

import br.com.weg.pessoadocumento.api.dto.request.PessoaRequestDTO;
import br.com.weg.pessoadocumento.api.dto.response.PessoaResponseDTO;
import br.com.weg.pessoadocumento.application.mapper.PessoaMapper;
import br.com.weg.pessoadocumento.domain.entity.Documento;
import br.com.weg.pessoadocumento.domain.entity.Pessoa;
import br.com.weg.pessoadocumento.domain.exception.PessoaNotFound;
import br.com.weg.pessoadocumento.infrastructure.persistence.DocumentoRepository;
import br.com.weg.pessoadocumento.infrastructure.persistence.PessoaRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PessoaService {

    private final PessoaRepository repository;
    private final PessoaMapper mapper;
    private final DocumentoRepository documentoRepository;

    public PessoaResponseDTO save(PessoaRequestDTO pessoaRequestDTO) {
        Documento documento = documentoRepository.findById(pessoaRequestDTO.documento_id())
                .orElseThrow();

        Pessoa pessoa = mapper.toEntity(pessoaRequestDTO);

        pessoa.setDocumento(documento);

        return mapper.toResponse(repository.save(pessoa));
    }

    public PessoaResponseDTO findById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(PessoaNotFound::new);
    }

}
