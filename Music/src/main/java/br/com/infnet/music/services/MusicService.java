package br.com.infnet.music.services;

import br.com.infnet.music.models.Music;
import br.com.infnet.music.models.MusicaFavorita;
import br.com.infnet.music.repositories.MusicRepository;
import br.com.infnet.music.repositories.MusicaFavoritaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class MusicService {

    private final MusicRepository musicRepository;
    private final MusicaFavoritaRepository musicaFavoritaRepository;

    public MusicService(MusicRepository musicRepository, MusicaFavoritaRepository musicaFavoritaRepository) {
        this.musicRepository = musicRepository;
        this.musicaFavoritaRepository = musicaFavoritaRepository;
    }

    public Music createMusic(Music music) {
        return this.musicRepository.save(music);
    }

    public Music getMusicById(Long id) {
        return this.musicRepository.findById(id)
                .orElseThrow(this::notFound);
    }

    public Music updateMusic(Long id, Music music) {
        getMusicById(id);

        return this.musicRepository.save(music);
    }

    public void deleteMusic(Long id) {
        getMusicById(id);
    }

    public Music favoritarMusica(MusicaFavorita musicaFavorita) {
        MusicaFavorita sample = this.musicaFavoritaRepository.save(musicaFavorita);

        return this.getMusicById(sample.getMusica().getId());
    }

    public void desfavoritarMusica(MusicaFavorita musicaFavorita) {
        this.musicaFavoritaRepository.delete(musicaFavorita);
    }

    public List<Music> listarMusicasFavoritas(Long userId) {
        return this.musicaFavoritaRepository
                .findByUserId(userId)
                .stream()
                .map(MusicaFavorita::getMusica)
                .toList();
    }

    private ResponseStatusException notFound() {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Recurso não encontrado");
    }
}
