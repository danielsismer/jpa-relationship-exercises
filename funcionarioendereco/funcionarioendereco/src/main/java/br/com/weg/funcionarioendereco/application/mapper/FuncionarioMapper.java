package br.com.weg.funcionarioendereco.application.mapper;

import org.springframework.stereotype.Component;

import br.com.weg.funcionarioendereco.api.dto.request.FuncionarioRequestDTO;
import br.com.weg.funcionarioendereco.api.dto.response.EnderecoResumoResponseDTO;
import br.com.weg.funcionarioendereco.api.dto.response.FuncionarioResponseDTO;
import br.com.weg.funcionarioendereco.domain.entity.Endereco;
import br.com.weg.funcionarioendereco.domain.entity.Funcionario;

@Component
public class FuncionarioMapper {

    public Funcionario toEntity(FuncionarioRequestDTO dto) {

        Funcionario funcionario = new Funcionario();
        funcionario.setNome(dto.nome());

        if (dto.endereco() != null) {
            Endereco endereco = new Endereco();
            endereco.setRua(dto.endereco().rua());
            endereco.setNumero(dto.endereco().numero());

            endereco.setFuncionario(funcionario);
            funcionario.setEndereco(endereco);
        }

        return funcionario;
    }

    public FuncionarioResponseDTO toResponse(Funcionario funcionario) {
        
        EnderecoResumoResponseDTO enderecoDTO = new EnderecoResumoResponseDTO(
                funcionario.getEndereco().getId(),
                funcionario.getEndereco().getRua(),
                funcionario.getEndereco().getNumero()
            );

        return new FuncionarioResponseDTO(
                funcionario.getId(),
                funcionario.getNome(),
                enderecoDTO
            );
    }
}