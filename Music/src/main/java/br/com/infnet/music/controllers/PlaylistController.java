package br.com.infnet.music.controllers;

import br.com.infnet.music.models.Music;
import br.com.infnet.music.models.Playlist;
import br.com.infnet.music.models.PlaylistMusica;
import br.com.infnet.music.services.PlaylistService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/playlist")
public class PlaylistController {

    private final PlaylistService playlistService;

    public PlaylistController(PlaylistService playlistService) {
        this.playlistService = playlistService;
    }

    @PostMapping("/")
    public ResponseEntity<Playlist> createPlaylist(@RequestBody Playlist playlist) {
        return ResponseEntity.ok(this.playlistService.save(playlist));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Playlist> getPlaylistById(@PathVariable Long id) {
        return ResponseEntity.ok(this.playlistService.findById(id));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Playlist>> getPlaylistByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(this.playlistService.listByUserId(userId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Playlist> updatePlaylist(@PathVariable Long id, @RequestBody Playlist playlist) {
        return ResponseEntity.ok(this.playlistService.updateName(id, playlist));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlaylist(@PathVariable Long id) {
        this.playlistService.deleteById(id);

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/adicionar")
    public ResponseEntity<Playlist> adicionarMusica(@RequestBody PlaylistMusica playlistMusica) {
        return ResponseEntity.ok(this.playlistService.adicionarMusica(playlistMusica));
    }

    @DeleteMapping("/remover")
    public ResponseEntity<Playlist> removerMusica(@RequestBody PlaylistMusica playlistMusica) {
        return ResponseEntity.ok(this.playlistService.removeMusica(playlistMusica));
    }

    @GetMapping("/{id}/musicas")
    public ResponseEntity<List<Music>> listarMusicas(@PathVariable Long id) {
        return ResponseEntity.ok(this.playlistService.listarMusicas(id));
    }
}
