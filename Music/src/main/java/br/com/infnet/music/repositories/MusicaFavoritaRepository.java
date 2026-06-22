package br.com.infnet.music.repositories;

import br.com.infnet.music.models.MusicaFavorita;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MusicaFavoritaRepository extends JpaRepository<MusicaFavorita, Long> {
    List<MusicaFavorita> findByUserId(Long userId);
}
