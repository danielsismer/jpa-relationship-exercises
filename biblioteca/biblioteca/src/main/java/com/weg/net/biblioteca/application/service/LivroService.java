package com.weg.net.biblioteca.application.service;

import com.weg.net.biblioteca.api.dto.request.LivroRequestDTO;
import com.weg.net.biblioteca.api.dto.response.LivroResponseDTO;
import com.weg.net.biblioteca.application.mapper.LivroMapper;
import com.weg.net.biblioteca.domain.entity.Livro;
import com.weg.net.biblioteca.domain.entity.Usuario;
import com.weg.net.biblioteca.infrastructure.persistence.LivroRepository;
import com.weg.net.biblioteca.infrastructure.persistence.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LivroService {

    private final LivroMapper mapper;
    private final LivroRepository repository;
    private final UsuarioRepository usuarioRepository;


    public LivroResponseDTO save(LivroRequestDTO livroRequestDTO) {
        return mapper.toResponse(repository.save(mapper.toEntity(livroRequestDTO)));
    }

}
