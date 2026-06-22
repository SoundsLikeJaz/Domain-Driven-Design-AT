package br.com.infnet.music.repositories;

import br.com.infnet.music.models.Music;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MusicRepository extends JpaRepository<Music, Long> {
}
