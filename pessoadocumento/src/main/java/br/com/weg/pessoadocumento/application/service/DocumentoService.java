package br.com.weg.pessoadocumento.application.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.weg.pessoadocumento.api.dto.request.DocumentoRequestDTO;
import br.com.weg.pessoadocumento.api.dto.response.DocumentoResponseDTO;
import br.com.weg.pessoadocumento.application.mapper.DocumentoMapper;
import br.com.weg.pessoadocumento.domain.entity.Documento;
import br.com.weg.pessoadocumento.domain.exception.DocumentoNotFound;
import br.com.weg.pessoadocumento.infrastructure.persistence.DocumentoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DocumentoService {

    private final DocumentoMapper mapper;
    private final DocumentoRepository repository;

    public DocumentoResponseDTO save(DocumentoRequestDTO documentoRequestDTO) {
        return mapper.toResponse(repository.save(mapper.toEntity(documentoRequestDTO)));
    }

    public DocumentoResponseDTO findById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(DocumentoNotFound::new);
    }

    public List<DocumentoResponseDTO> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public void delete(Long id) {
        Documento documento = repository.findById(id)
                .orElseThrow(DocumentoNotFound::new);

        repository.delete(documento);
    }

}
