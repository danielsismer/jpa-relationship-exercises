package br.com.weg.pessoadocumento.api.dto.response;

public record PessoaResponseDTO(
    Long id,
    String nome,
    DocumentoPessoaReponseDTO documento
) {
} 