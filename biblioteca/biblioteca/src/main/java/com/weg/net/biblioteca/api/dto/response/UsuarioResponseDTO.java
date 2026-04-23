package com.weg.net.biblioteca.api.dto.response;

import java.util.List;

public record UsuarioResponseDTO(
        Long id,
        String nome,
        ContatoResponseDTO contato,
        List<String> livros_emprestados
) {
}
