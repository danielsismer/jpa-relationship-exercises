package br.com.weg.funcionarioendereco.api.dto.response;

public record FuncionarioResponseDTO (
    Long id,
    String nome,
    EnderecoResumoResponseDTO endereco 
){}