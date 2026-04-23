package br.com.weg.funcionarioendereco.api.dto.response;

public record EnderecoResponseDTO(
    Long id,
    String rua,
    double numero
) {
    
}
