package br.com.weg.cursoaluno.infrastructure.persistence;

import br.com.weg.cursoaluno.domain.entity.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {
}
