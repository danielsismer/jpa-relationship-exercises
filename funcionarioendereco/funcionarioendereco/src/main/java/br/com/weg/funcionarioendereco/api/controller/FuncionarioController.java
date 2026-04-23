package br.com.weg.funcionarioendereco.api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.weg.funcionarioendereco.api.dto.request.FuncionarioRequestDTO;
import br.com.weg.funcionarioendereco.api.dto.response.FuncionarioResponseDTO;
import br.com.weg.funcionarioendereco.application.service.FuncionarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/funcionarios")
@RequiredArgsConstructor
public class FuncionarioController {

    private final FuncionarioService service;

    @PostMapping
    public ResponseEntity<FuncionarioResponseDTO> save(
            @RequestBody @Valid FuncionarioRequestDTO funcionarioRequestDTO) {
        return ResponseEntity
                .status(201)
                .body(service.save(funcionarioRequestDTO));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FuncionarioResponseDTO> findById(@PathVariable Long id){
        return ResponseEntity
        .status(200)
        .body(service.findById(id));
    }
}
