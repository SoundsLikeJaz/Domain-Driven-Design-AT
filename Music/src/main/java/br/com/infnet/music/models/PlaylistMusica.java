package br.com.infnet.music.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Data
public class PlaylistMusica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "playlistId")
    private Playlist playlist;

    @ManyToOne
    @JoinColumn(name = "musicaId")
    private Music music;

    private int ordem;
}
