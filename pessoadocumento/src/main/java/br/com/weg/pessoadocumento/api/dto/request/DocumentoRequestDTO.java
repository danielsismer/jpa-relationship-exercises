package br.com.weg.pessoadocumento.api.dto.request;

import br.com.weg.pessoadocumento.domain.entity.enums.Tipo;

public record DocumentoRequestDTO(
    String numero,
    Tipo tipo
) {
    
}
