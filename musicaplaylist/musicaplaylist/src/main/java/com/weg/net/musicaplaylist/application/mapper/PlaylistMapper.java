package com.weg.net.musicaplaylist.application.mapper;

import com.weg.net.musicaplaylist.api.dto.request.PlaylistRequestDTO;
import com.weg.net.musicaplaylist.api.dto.response.PlaylistResponseDTO;
import com.weg.net.musicaplaylist.domain.entity.Musica;
import com.weg.net.musicaplaylist.domain.entity.Playlist;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PlaylistMapper {

    public Playlist toEntity(PlaylistRequestDTO playlistRequestDTO){
        return new Playlist(
                playlistRequestDTO.nome()
        );
    }

    public PlaylistResponseDTO toResponse(Playlist playlist){

        List<String> musicas_nome = playlist.getMusicas() == null ?
                List.of() :
                playlist.getMusicas()
                        .stream()
                        .map(Musica::getNome)
                        .toList();

        return new PlaylistResponseDTO(
                playlist.getId(),
                playlist.getNome(),
                musicas_nome
        );
    }

}
