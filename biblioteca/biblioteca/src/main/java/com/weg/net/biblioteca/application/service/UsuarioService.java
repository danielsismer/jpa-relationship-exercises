package com.weg.net.biblioteca.application.service;

import com.weg.net.biblioteca.api.dto.request.UsuarioRequestDTO;
import com.weg.net.biblioteca.api.dto.response.UsuarioResponseDTO;
import com.weg.net.biblioteca.application.mapper.UsuarioMapper;
import com.weg.net.biblioteca.domain.entity.Livro;
import com.weg.net.biblioteca.domain.entity.Usuario;
import com.weg.net.biblioteca.infrastructure.persistence.LivroRepository;
import com.weg.net.biblioteca.infrastructure.persistence.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioMapper mapper;
    private final UsuarioRepository repository;
    private final LivroRepository livroRepository;

    public UsuarioResponseDTO save(UsuarioRequestDTO usuarioRequestDTO) {
        return mapper.toResponse(repository.save(mapper.toEntity(usuarioRequestDTO)));
    }

    public List<UsuarioResponseDTO> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public UsuarioResponseDTO emprestar(Long usuarioId, Long livroId) {
        Usuario usuario = repository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuario nao encontrado"));

        Livro livro = livroRepository.findById(livroId)
                .orElseThrow(() -> new RuntimeException("Livro nao encontrado"));

        usuario.getLivrosEmprestados().add(livro);

        return mapper.toResponse(repository.save(usuario));
    }

}
