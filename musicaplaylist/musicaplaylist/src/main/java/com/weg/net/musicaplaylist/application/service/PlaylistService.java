package com.weg.net.musicaplaylist.application.service;

import com.weg.net.musicaplaylist.api.dto.request.PlaylistRequestDTO;
import com.weg.net.musicaplaylist.api.dto.response.PlaylistResponseDTO;
import com.weg.net.musicaplaylist.application.mapper.PlaylistMapper;
import com.weg.net.musicaplaylist.domain.exception.PlaylistNotFound;
import com.weg.net.musicaplaylist.infrastructure.persistence.PlaylistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PlaylistService {

    private final PlaylistMapper mapper;
    private final PlaylistRepository repository;

    public PlaylistResponseDTO save(PlaylistRequestDTO playlisRequestDTO) {
        return mapper.toResponse(repository.save(mapper.toEntity(playlisRequestDTO)));
    }

    public PlaylistResponseDTO findById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(PlaylistNotFound::new);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
