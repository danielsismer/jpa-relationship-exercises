package br.com.weg.funcionarioendereco.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.weg.funcionarioendereco.domain.entity.Funcionario;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {

    
} 