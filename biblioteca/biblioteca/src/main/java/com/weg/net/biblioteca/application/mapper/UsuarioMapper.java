package com.weg.net.biblioteca.application.mapper;

import com.weg.net.biblioteca.api.dto.request.UsuarioRequestDTO;
import com.weg.net.biblioteca.api.dto.response.ContatoResponseDTO;
import com.weg.net.biblioteca.api.dto.response.UsuarioResponseDTO;
import com.weg.net.biblioteca.domain.entity.Contato;
import com.weg.net.biblioteca.domain.entity.Livro;
import com.weg.net.biblioteca.domain.entity.Usuario;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UsuarioMapper {

    public Usuario toEntity(UsuarioRequestDTO dto) {
        Contato contato = new Contato(
                dto.contato().email(),
                dto.contato().telefone()
        );

        Usuario usuario = new Usuario();
        usuario.setNome(dto.nome());
        usuario.setContato(contato);

        return usuario;
    }

    public UsuarioResponseDTO toResponse(Usuario usuario) {

        ContatoResponseDTO contato = null;

        if (usuario.getContato() != null) {
            contato = new ContatoResponseDTO(
                    usuario.getContato().getId(),
                    usuario.getContato().getEmail(),
                    usuario.getContato().getTelefone()
            );
        }

        List<String> livros_nome = usuario.getLivrosEmprestados() == null ?
                List.of() :
                usuario.getLivrosEmprestados()
                        .stream()
                        .map(Livro::getTitulo)
                        .toList();

        return new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getNome(),
                contato,
                livros_nome
        );
    }
}
