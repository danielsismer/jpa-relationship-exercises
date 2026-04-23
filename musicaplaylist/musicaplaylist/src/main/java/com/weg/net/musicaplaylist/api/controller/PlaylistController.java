package com.weg.net.musicaplaylist.api.controller;

import com.weg.net.musicaplaylist.api.dto.request.PlaylistRequestDTO;
import com.weg.net.musicaplaylist.api.dto.response.PlaylistResponseDTO;
import com.weg.net.musicaplaylist.application.service.PlaylistService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/playlist")
public class PlaylistController {

    private final PlaylistService service;

    @PostMapping
    public ResponseEntity<PlaylistResponseDTO> save(@RequestBody @Valid PlaylistRequestDTO playlisRequestDTO){
        return ResponseEntity
                .status(201)
                .body(service.save(playlisRequestDTO));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlaylistResponseDTO> findById(@PathVariable Long id){
        return ResponseEntity
                .status(200)
                .body(service.findById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity
                .status(204)
                .build();
    }

}
