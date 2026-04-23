package br.com.weg.pessoadocumento.api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.weg.pessoadocumento.api.dto.request.PessoaRequestDTO;
import br.com.weg.pessoadocumento.api.dto.response.PessoaResponseDTO;
import br.com.weg.pessoadocumento.application.service.PessoaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/pessoas")
public class PessoaController {

    private final PessoaService service;

    @PostMapping
    public ResponseEntity<PessoaResponseDTO> save(@RequestBody @Valid PessoaRequestDTO pessoaRequestDTO) {
        return ResponseEntity
                .status(201)
                .body(service.save(pessoaRequestDTO));
    }

    @GetMapping("{id}")
    public ResponseEntity<PessoaResponseDTO> findById(@PathVariable Long id) {
        return ResponseEntity
                .status(200)
                .body(service.findById(id));
    }

}
