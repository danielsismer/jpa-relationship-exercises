package br.com.weg.pessoadocumento.api.dto.response;

import br.com.weg.pessoadocumento.domain.entity.enums.Tipo;

public record DocumentoPessoaReponseDTO(
    String numero,
    Tipo tipo
) {
    
}
