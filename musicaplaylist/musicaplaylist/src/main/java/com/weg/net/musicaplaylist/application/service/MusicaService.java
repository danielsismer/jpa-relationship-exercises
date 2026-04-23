package com.weg.net.musicaplaylist.application.service;

import com.weg.net.musicaplaylist.api.dto.request.MusicaRequestDTO;
import com.weg.net.musicaplaylist.api.dto.response.MusicaResponseDTO;
import com.weg.net.musicaplaylist.application.mapper.MusicaMapper;
import com.weg.net.musicaplaylist.domain.entity.Musica;
import com.weg.net.musicaplaylist.domain.entity.Playlist;
import com.weg.net.musicaplaylist.domain.exception.MusicaNotFound;
import com.weg.net.musicaplaylist.domain.exception.PlaylistNotFound;
import com.weg.net.musicaplaylist.infrastructure.persistence.MusicaRepository;
import com.weg.net.musicaplaylist.infrastructure.persistence.PlaylistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MusicaService {

    private final MusicaMapper mapper;
    private final MusicaRepository repository;
    private final PlaylistRepository playlistRepository;


    public MusicaResponseDTO save(MusicaRequestDTO musicaRequestDTO) {
        return mapper.toResponse(repository.save(mapper.toEntity(musicaRequestDTO)));
    }

    public MusicaResponseDTO findById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(MusicaNotFound::new);
    }

    public MusicaResponseDTO addMusica(Long musicaId, Long playlisId) {
        Playlist playlist = playlistRepository.findById(playlisId)
                .orElseThrow(PlaylistNotFound::new);

        Musica musica = repository.findById(musicaId)
                .orElseThrow(MusicaNotFound::new);

        musica.getPlaylists().add(playlist);

        return mapper.toResponse(repository.save(musica));

    }

    public List<MusicaResponseDTO> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
}
