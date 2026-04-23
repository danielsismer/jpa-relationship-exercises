package br.com.weg.funcionarioendereco.api.dto.response;

public record EnderecoResumoResponseDTO(
    Long id,
    String rua,
    Long numero
) {}