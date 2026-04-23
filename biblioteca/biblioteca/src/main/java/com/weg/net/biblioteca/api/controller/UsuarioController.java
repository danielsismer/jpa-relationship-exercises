package com.weg.net.biblioteca.api.controller;

import com.weg.net.biblioteca.api.dto.request.UsuarioRequestDTO;
import com.weg.net.biblioteca.api.dto.response.LivroResponseDTO;
import com.weg.net.biblioteca.api.dto.response.UsuarioResponseDTO;
import com.weg.net.biblioteca.application.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> save(@RequestBody @Valid UsuarioRequestDTO usuarioRequestDTO){
        return ResponseEntity
                .status(201)
                .body(service.save(usuarioRequestDTO));
    }

    @GetMapping
    public ResponseEntity<List<UsuarioResponseDTO>> findAll(){
        return ResponseEntity
                .status(200)
                .body(service.findAll());
    }

    @PutMapping("/{livroId}/usuario/{usuarioId}")
    public ResponseEntity<UsuarioResponseDTO> emprestar(@PathVariable Long livroId, @PathVariable Long usuarioId){
        return ResponseEntity
                .status(200)
                .body(service.emprestar(livroId, usuarioId));
    }
}
