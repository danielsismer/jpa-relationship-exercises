package br.com.weg.cursoaluno.api.controller;

import br.com.weg.cursoaluno.api.dto.request.AlunoRequestDTO;
import br.com.weg.cursoaluno.api.dto.response.AlunoResponseDTO;
import br.com.weg.cursoaluno.application.service.AlunoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/alunos")
public class AlunoController {

    private final AlunoService service;

    @PostMapping
    public ResponseEntity<AlunoResponseDTO> save(@RequestBody @Valid AlunoRequestDTO alunoRequestDTO){
        return ResponseEntity
                .status(201)
                .body(service.save(alunoRequestDTO));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlunoResponseDTO> findById(@PathVariable Long id){
        return ResponseEntity
                .status(200)
                .body(service.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<AlunoResponseDTO>> findAçll(){
        return ResponseEntity
                .status(200)
                .body(service.findAll());
    }

    @PutMapping("/{alunoId}/curso/{cursoId}")
    public ResponseEntity<AlunoResponseDTO> associar(@PathVariable Long alunoId, @PathVariable Long cursoId){
        return ResponseEntity
                .status(200)
                .body(service.associar(alunoId, cursoId));
    }

}
