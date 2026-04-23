package com.weg.net.musicaplaylist.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "musica")
public class Musica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String artista;

    @ManyToMany
    @JoinTable(
            name = "musica_playlist",
            joinColumns = @JoinColumn(name = "musica_id"),
            inverseJoinColumns = @JoinColumn(name= "playlist_id")
    )
    private List<Playlist> playlists;

    public Musica(String nome, String artista) {
        this.nome = nome;
        this.artista = artista;
    }
}
