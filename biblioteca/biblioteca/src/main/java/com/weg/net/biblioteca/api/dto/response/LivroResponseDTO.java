package com.weg.net.biblioteca.api.dto.response;

import java.util.List;

public record LivroResponseDTO (
        Long id,
        String titulo,
        String autor
) {
}
