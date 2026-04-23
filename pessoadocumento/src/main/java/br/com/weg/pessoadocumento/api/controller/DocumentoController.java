package br.com.weg.pessoadocumento.api.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.weg.pessoadocumento.api.dto.request.DocumentoRequestDTO;
import br.com.weg.pessoadocumento.api.dto.response.DocumentoResponseDTO;
import br.com.weg.pessoadocumento.application.service.DocumentoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/documentos")
@RequiredArgsConstructor
public class DocumentoController {

    private final DocumentoService service;

    @PostMapping
    public ResponseEntity<DocumentoResponseDTO> save(@RequestBody @Valid DocumentoRequestDTO documentoRequestDTO) {
        return ResponseEntity
                .status(201)
                .body(service.save(documentoRequestDTO));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DocumentoResponseDTO> findById(@PathVariable Long id) {
        return ResponseEntity
                .status(200)
                .body(service.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<DocumentoResponseDTO>> findAll() {
        return ResponseEntity
                .status(200)
                .body(service.findAll());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity
                .status(204)
                .build();
    }

}
