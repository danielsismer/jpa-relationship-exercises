package com.weg.net.musicaplaylist.api.controller;

import com.weg.net.musicaplaylist.api.dto.request.MusicaRequestDTO;
import com.weg.net.musicaplaylist.api.dto.response.MusicaResponseDTO;
import com.weg.net.musicaplaylist.application.service.MusicaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/musicas")
@RequiredArgsConstructor
public class MusicaController {

    private final MusicaService service;

    @PostMapping
    public ResponseEntity<MusicaResponseDTO> save(@RequestBody @Valid MusicaRequestDTO musicaRequestDTO){
        return ResponseEntity
                .status(201)
                .body(service.save(musicaRequestDTO));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MusicaResponseDTO> findById(@PathVariable Long id){
        return ResponseEntity
                .status(200)
                .body(service.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<MusicaResponseDTO>> findAll(){
        return ResponseEntity
                .status(200)
                .body(service.findAll());
    }

    @PutMapping("/{musicaId}/playlist/{playlistId}")
    public ResponseEntity<MusicaResponseDTO> addMusicaToPlaylist(@PathVariable Long musicaId, @PathVariable Long playlistId){
        return ResponseEntity
                .status(200)
                .body(service.addMusica(musicaId, playlistId));
    }

}
