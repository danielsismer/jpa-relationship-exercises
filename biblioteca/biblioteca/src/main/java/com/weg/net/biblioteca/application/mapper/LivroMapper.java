package com.weg.net.biblioteca.application.mapper;

import com.weg.net.biblioteca.api.dto.request.LivroRequestDTO;
import com.weg.net.biblioteca.api.dto.response.LivroResponseDTO;
import com.weg.net.biblioteca.api.dto.response.UsuarioResponseDTO;
import com.weg.net.biblioteca.domain.entity.Livro;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class LivroMapper {

    public Livro toEntity(LivroRequestDTO livroRequestDTO){
        return new Livro(
                livroRequestDTO.titulo(),
                livroRequestDTO.autor()
        );
    }

    public LivroResponseDTO toResponse(Livro livro){


        return new LivroResponseDTO(
                livro.getId(),
                livro.getTitulo(),
                livro.getAutor()
        );
    }

}
