package br.com.weg.pessoadocumento.application.mapper;

import org.springframework.stereotype.Component;

import br.com.weg.pessoadocumento.api.dto.request.PessoaRequestDTO;
import br.com.weg.pessoadocumento.api.dto.response.DocumentoPessoaReponseDTO;
import br.com.weg.pessoadocumento.api.dto.response.PessoaResponseDTO;
import br.com.weg.pessoadocumento.domain.entity.Pessoa;

@Component
public class PessoaMapper {
    
    public PessoaResponseDTO toResponse(Pessoa pessoa){

        DocumentoPessoaReponseDTO documento = new DocumentoPessoaReponseDTO(pessoa.getDocumento().getNumero(), pessoa.getDocumento().getTipo());

        return new PessoaResponseDTO(
            pessoa.getId(),
            pessoa.getNome(),
            documento
        );
    }

    public Pessoa toEntity(PessoaRequestDTO pessoaRequestDTO){
        return new Pessoa(
            pessoaRequestDTO.nome()
        );
    }



}
