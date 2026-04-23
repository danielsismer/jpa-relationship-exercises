package com.weg.net.musicaplaylist.api.dto.response;

import java.util.List;

public record PlaylistResponseDTO(
        Long id,
        String nome,
        List<String> musicas_nome
) {
}
