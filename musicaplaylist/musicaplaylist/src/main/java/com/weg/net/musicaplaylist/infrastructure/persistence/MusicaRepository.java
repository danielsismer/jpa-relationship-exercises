package com.weg.net.musicaplaylist.infrastructure.persistence;

import com.weg.net.musicaplaylist.domain.entity.Musica;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MusicaRepository extends JpaRepository<Musica, Long> {
}
