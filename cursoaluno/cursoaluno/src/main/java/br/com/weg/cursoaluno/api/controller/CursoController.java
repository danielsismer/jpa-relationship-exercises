package br.com.weg.cursoaluno.api.controller;

import br.com.weg.cursoaluno.api.dto.request.CursoRequestDTO;
import br.com.weg.cursoaluno.api.dto.response.CursoResponseDTO;
import br.com.weg.cursoaluno.application.service.CursoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/cursos")
public class CursoController {

    private final CursoService service;

    @PostMapping
    public ResponseEntity<CursoResponseDTO> save(@RequestBody @Valid CursoRequestDTO cursoRequestDTO){
        return ResponseEntity
                .status(201)
                .body(service.save(cursoRequestDTO));
    }


    @GetMapping("/{id}")
    public ResponseEntity<CursoResponseDTO> findById(@PathVariable Long id){
        return ResponseEntity
                .status(200)
                .body(service.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<CursoResponseDTO>> findAll(){
        return ResponseEntity
                .status(200)
                .body(service.findAll());
    }

}
