package team24.twentyfourframes.backend.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;


import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import team24.twentyfourframes.backend.model.Card;
import team24.twentyfourframes.backend.model.Song;
import team24.twentyfourframes.backend.model.Tag;
import team24.twentyfourframes.backend.service.CardService;
import team24.twentyfourframes.backend.service.SongService;
import team24.twentyfourframes.backend.service.TagService;
import team24.twentyfourframes.backend.service.UserService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/songs")
public class SongController {

    private SongService songService;
    private UserService userService;
    private CardService cardService;
    private TagService tagService;

    SongController(SongService songService, UserService userService,CardService cardService, TagService tagService) {
        this.songService = songService;
        this.userService = userService;
        this.cardService = cardService;
        this.tagService = tagService;
    }

    @GetMapping
    public List<Song> getAllSongs() {
        return songService.getAllSongs();
    }

    @GetMapping("/{username}")
    public List<Song> getAllSongs(@PathVariable String username) {
        return userService.getAllSongsByUsername(username);
    }

    @GetMapping("/url/{RFID}")
    public String getUrlByRFID(@PathVariable String rfid) {
        return songService.getUrlByRFID(rfid);
    }

    @PostMapping
    public Song addSong(@Valid @RequestBody Song song) {
        return songService.addSong(song);
    }

    @DeleteMapping("/{songId}")
    public String deleteSong(@PathVariable Long songId) {
        return songService.deleteSong(songId);
    }

    @PostMapping("/toggle")
    public String startMusic() {
        return songService.toggleMusic();
    }

    @PostMapping("/stop")
    public String stopMusic() {
        return songService.stopMusic();
    }

    @PostMapping("/skip")
    public String skipMusic() {
        return songService.skipMusis();
    }

    @PostMapping("/{rfidUid}")
    public void getRfidUid(@PathVariable String rfidUid) {
        System.out.println("RFID UID: " + rfidUid + " retrieved successfully.");
        Optional<Card> card = cardService.getCardByRfidUid(rfidUid);
        if (card.isPresent()) {
            System.out.println("RFID belongs to a Card.");
            cardService.playCardByRfidUid(rfidUid);
            return;
        }
        Optional<Tag> tag = tagService.getTagByRfidUid(rfidUid);
        if (tag.isPresent()) {
            System.out.println("RFID belongs to a Tag.");
            tagService.playTagByRfidUid(rfidUid);
            return;
        }
        System.out.println("RFID UID: " + rfidUid + " not found.");
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler({ MethodArgumentNotValidException.class })
    public Map<String, String> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        for (FieldError error : ex.getFieldErrors()) {
            String fieldName = error.getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        }
        return errors;
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler({ RuntimeException.class })
    public Map<String, String> handleRuntimeExceptions(RuntimeException ex) {
        Map<String, String> errors = new HashMap<>();
        errors.put("error", ex.getMessage());
        return errors;
    }

}
