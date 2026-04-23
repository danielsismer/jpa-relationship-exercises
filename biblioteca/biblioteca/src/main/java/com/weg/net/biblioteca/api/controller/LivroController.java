package com.weg.net.biblioteca.api.controller;

import com.weg.net.biblioteca.api.dto.request.LivroRequestDTO;
import com.weg.net.biblioteca.api.dto.response.LivroResponseDTO;
import com.weg.net.biblioteca.application.service.LivroService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/livros")
@RequiredArgsConstructor
public class LivroController {

    private final LivroService service;

    @PostMapping
    public ResponseEntity<LivroResponseDTO> save(@RequestBody @Valid LivroRequestDTO livroRequestDTO){
        return ResponseEntity
                .status(201)
                .body(service.save(livroRequestDTO));
    }



}
