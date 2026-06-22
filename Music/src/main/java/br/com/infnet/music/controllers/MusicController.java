package br.com.infnet.music.controllers;

import br.com.infnet.music.models.Music;
import br.com.infnet.music.models.MusicaFavorita;
import br.com.infnet.music.services.MusicService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/music")
public class MusicController {

    private final MusicService musicService;

    public MusicController(MusicService musicService) {
        this.musicService = musicService;
    }

    @PostMapping("/")
    public ResponseEntity<Music> createMusic(@RequestBody Music music) {
        return ResponseEntity.ok(this.musicService.createMusic(music));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Music> getMusicById(@PathVariable Long id) {
        return ResponseEntity.ok(this.musicService.getMusicById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Music> updateMusic(@PathVariable Long id, @RequestBody Music music) {
        return ResponseEntity.ok(this.musicService.updateMusic(id, music));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMusic(@PathVariable Long id) {
        this.musicService.deleteMusic(id);

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/favoritar")
    public ResponseEntity<Music> favoritarMusica(@RequestBody MusicaFavorita musicaFavorita) {
        return ResponseEntity.ok(this.musicService.favoritarMusica(musicaFavorita));
    }

    @DeleteMapping("/desfavoritar")
    public ResponseEntity<Void> desfavoritarMusica(@RequestBody MusicaFavorita musicaFavorita) {
        this.musicService.desfavoritarMusica(musicaFavorita);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/listar/{userId}")
    public ResponseEntity<List<Music>> listarFavoritas(@PathVariable Long userId) {
        return ResponseEntity.ok(this.musicService.listarMusicasFavoritas(userId));
    }
}
