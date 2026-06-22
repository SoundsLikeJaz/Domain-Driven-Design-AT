package br.com.infnet.music.repositories;

import br.com.infnet.music.models.PlaylistMusica;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlaylistMusicaRepository extends JpaRepository<PlaylistMusica, Long> {
    List<PlaylistMusica> findByPlaylistIdOrderByOrdem(Long playlistId);
}
