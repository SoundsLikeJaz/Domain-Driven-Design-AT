package br.com.infnet.music.services;

import br.com.infnet.music.models.Music;
import br.com.infnet.music.models.Playlist;
import br.com.infnet.music.models.PlaylistMusica;
import br.com.infnet.music.repositories.PlaylistMusicaRepository;
import br.com.infnet.music.repositories.PlaylistRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PlaylistService {

    private final PlaylistRepository playlistRepository;
    private final PlaylistMusicaRepository playlistMusicaRepository;

    public PlaylistService(PlaylistRepository playlistRepository, PlaylistMusicaRepository playlistMusicaRepository) {
        this.playlistRepository = playlistRepository;
        this.playlistMusicaRepository = playlistMusicaRepository;
    }

    public Playlist save(Playlist playlist) {
        return playlistRepository.save(playlist);
    }

    public List<Playlist> listByUserId(Long userId) {
        return playlistRepository.findByUserId(userId);
    }

    public Playlist findById(Long id) {
        return playlistRepository.findById(id)
                .orElseThrow(this::notFound);
    }

    public Playlist updateName(Long id, Playlist playlist) {
        Playlist sample = findById(id);

        sample.setName(playlist.getName());

        return playlistRepository.save(sample);
    }

    public void deleteById(Long id) {
        playlistRepository.deleteById(id);
    }

    public Playlist adicionarMusica(PlaylistMusica playlistMusica) {
        playlistMusicaRepository.save(playlistMusica);

        return findById(playlistMusica.getPlaylist().getId());
    }

    public Playlist removeMusica(PlaylistMusica playlistMusica) {
        playlistMusicaRepository.delete(playlistMusica);

        return findById(playlistMusica.getPlaylist().getId());
    }

    public List<Music> listarMusicas(Long playlistId) {
        return playlistMusicaRepository
                .findByPlaylistIdOrderByOrdem(playlistId)
                .stream()
                .map(PlaylistMusica::getMusic)
                .toList();
    }

    private ResponseStatusException notFound() {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Recurso não encontrado");
    }
}
