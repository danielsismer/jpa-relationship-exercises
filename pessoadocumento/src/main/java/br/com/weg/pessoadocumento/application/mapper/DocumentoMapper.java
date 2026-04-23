package br.com.weg.pessoadocumento.application.mapper;

import org.springframework.stereotype.Component;

import br.com.weg.pessoadocumento.api.dto.request.DocumentoRequestDTO;
import br.com.weg.pessoadocumento.api.dto.response.DocumentoResponseDTO;
import br.com.weg.pessoadocumento.domain.entity.Documento;

@Component
public class DocumentoMapper {

    public Documento toEntity(DocumentoRequestDTO documentoRequestDTO){
        return new Documento(
            documentoRequestDTO.numero(),
            documentoRequestDTO.tipo()
        );
    }

    public DocumentoResponseDTO toResponse(Documento documento){
        return new DocumentoResponseDTO(
            documento.getId(),
            documento.getNumero(),
            documento.getTipo()
        );
    }
    
}
