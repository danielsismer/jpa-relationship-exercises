package com.weg.net.musicaplaylist.infrastructure.persistence;

import com.weg.net.musicaplaylist.domain.entity.Playlist;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlaylistRepository extends JpaRepository<Playlist, Long> {
}
