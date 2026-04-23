package com.weg.net.biblioteca.infrastructure.persistence;

import com.weg.net.biblioteca.domain.entity.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {
}
