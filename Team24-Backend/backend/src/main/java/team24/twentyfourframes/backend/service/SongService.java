package team24.twentyfourframes.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import team24.twentyfourframes.backend.model.MusicControl;
import team24.twentyfourframes.backend.model.Song;
import team24.twentyfourframes.backend.repository.CardRepository;
import team24.twentyfourframes.backend.repository.SongRepository;

@Service
public class SongService {

    private SongRepository songRepository;
    private CardRepository cardRepository;
    private WebSocketService webSocketService;
    private TagService tagService;

    public SongService(SongRepository songRepository, CardRepository cardRepository, WebSocketService webSocketService, TagService tagService) {
        this.songRepository = songRepository;
        this.cardRepository = cardRepository;
        this.webSocketService = webSocketService;
        this.tagService = tagService;
    }

    public List<Song> getAllSongs() {
        return songRepository.findAll();
    }

    public boolean songExists(String url) {
        return songRepository.existsByUrl(url);
    }

    public String getUrlByRFID(String rfid) {
        return cardRepository.findById(rfid).orElseThrow(
                () -> new RuntimeException("Card with RFID UID: " + rfid + " not found.")).getSong().getUrl();
    }

    @Transactional
    public String deleteSong(Long songId) {
        try {
            cardRepository.deleteBySongId(songId);
            songRepository.deleteById(songId);
            return "song was deleted successfully";
        } catch (Exception error) {
            throw new RuntimeException(error.getMessage());
        }
    }

    public Song addSong(Song song) {
        if (songExists(song.getUrl())) {
            throw new RuntimeException("Song already exists.");
        } else {
            return songRepository.save(song);
        }
    }

    public String toggleMusic() {
        MusicControl command = new MusicControl("TOGGLE");
        webSocketService.sendToAll(command);
        return "Music toggled!";
    }

    public String stopMusic() {
        MusicControl command = new MusicControl("STOP");
        webSocketService.sendToAll(command);

        tagService.stopScheduler();

        return "Music stopped!";
    }

    public String skipMusis(){
        MusicControl command = new MusicControl("SKIP");
        webSocketService.sendToAll(command);
        return "Music skipped!";
    }
}
