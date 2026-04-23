package br.com.weg.cursoaluno.infrastructure.persistence;

import br.com.weg.cursoaluno.domain.entity.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Long> {
}
