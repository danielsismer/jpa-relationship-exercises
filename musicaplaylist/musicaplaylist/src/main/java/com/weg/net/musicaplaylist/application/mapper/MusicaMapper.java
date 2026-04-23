package com.weg.net.musicaplaylist.application.mapper;

import com.weg.net.musicaplaylist.api.dto.request.MusicaRequestDTO;
import com.weg.net.musicaplaylist.api.dto.response.MusicaResponseDTO;
import com.weg.net.musicaplaylist.domain.entity.Musica;
import com.weg.net.musicaplaylist.domain.entity.Playlist;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MusicaMapper {

    public Musica toEntity(MusicaRequestDTO musicaRequestDTO) {
        return new Musica(musicaRequestDTO.nome(), musicaRequestDTO.artista());
    }

    public MusicaResponseDTO toResponse(Musica musica) {
        List<Long> musicas_id = musica.getPlaylists() == null ?
                List.of() :
                musica.getPlaylists()
                        .stream()
                        .map(Playlist::getId)
                        .toList();

        return new MusicaResponseDTO(
                musica.getId(),
                musica.getNome(),
                musica.getArtista(),
                musicas_id
        );
    }

}
