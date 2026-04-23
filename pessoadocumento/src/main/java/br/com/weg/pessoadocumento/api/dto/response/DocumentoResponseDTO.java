package br.com.weg.pessoadocumento.api.dto.response;

import br.com.weg.pessoadocumento.domain.entity.enums.Tipo;

public record DocumentoResponseDTO (
    Long id,
    String numero,
    Tipo tipo
){
    
}
