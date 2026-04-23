package com.weg.net.musicaplaylist.api.dto.response;

import java.util.List;

public record MusicaResponseDTO(
        Long id,
        String nome,
        String artista,
        List<Long> playlists_id
) {
}
