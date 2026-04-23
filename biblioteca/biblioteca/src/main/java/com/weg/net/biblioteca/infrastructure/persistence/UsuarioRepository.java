package com.weg.net.biblioteca.infrastructure.persistence;

import com.weg.net.biblioteca.domain.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
