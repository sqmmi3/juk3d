package team24.twentyfourframes.backend.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;
import java.util.Set;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

public class SongTest {
    
    private static ValidatorFactory validatorFactory;
    private static Validator validator;

    private String title = "Livin' la Vida Loca";
    private String url = "https://example.com/livin-la-vida-loca.mp3"; 
    private String artist = "Ricky Martin";
    private Duration duration = Duration.ofSeconds(200);

    @BeforeAll
    public static void createValidator() {
        validatorFactory = Validation.buildDefaultValidatorFactory();
        validator = validatorFactory.getValidator();
    }

    @AfterAll
    public static void close() {
        validatorFactory.close();
    }

    @Test
    public void whenGivenValidInputForSong_whenCreatingSong_SongIsCreatedWithRightFields() { 
        Song song = new Song(title, url,artist, duration);

        assertEquals(title, song.getTitle());
        assertEquals(url, song.getUrl());

        Set<ConstraintViolation<Song>> violations = validator.validate(song);
        assertTrue(violations.isEmpty(), "No validation errors should occur for valid input.");
    }

    @Test
    public void whenGivenInvalidUrl_forSong_ValidationFails() {
        Song song1 = new Song(title, null,artist, duration);
        Song song2 = new Song(title, "", artist, duration);

        Set<ConstraintViolation<Song>> violations1 = validator.validate(song1);
        assertFalse(violations1.isEmpty());
        assertEquals("Url cannot be empty", violations1.iterator().next().getMessage());

        Set<ConstraintViolation<Song>> violations2 = validator.validate(song2);
        assertFalse(violations2.isEmpty());
        assertEquals("Url cannot be empty", violations2.iterator().next().getMessage());
    }

    

    @Test
    public void whenGivenNullDuration_forSong_ValidationFails() {
        Song song1 = new Song(title, url,artist, null);

        Set<ConstraintViolation<Song>> violations1 = validator.validate(song1);
        assertFalse(violations1.isEmpty());
        assertEquals("Duration cannot be null", violations1.iterator().next().getMessage());
    }

    @Test
    public void whenGivenInvalidArtist_forSong_ValidationFails() {
        Song song1 = new Song(title, url,"", duration);
        Song song2 = new Song(title, url,null, duration);

        Set<ConstraintViolation<Song>> violations1 = validator.validate(song1);
        assertFalse(violations1.isEmpty());
        assertEquals("Artist cannot be empty", violations1.iterator().next().getMessage());

        Set<ConstraintViolation<Song>> violations2 = validator.validate(song2);
        assertFalse(violations2.isEmpty());
        assertEquals("Artist cannot be empty", violations2.iterator().next().getMessage());
    }
}
