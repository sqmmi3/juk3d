package team24.twentyfourframes.backend.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

public class TagTest {

    private static ValidatorFactory validatorFactory;
    private static Validator validator;

    private String rfidUid = "695aee2";
    private List<Song> testSongs = List.of(
            new Song("Song 1", "url1", "Artist 1",Duration.ofSeconds(200)), 
            new Song("Song 2", "url2", "Artist 2",Duration.ofSeconds(200)),
            new Song("Song 3", "url3", "Artist 3",Duration.ofSeconds(200))
    );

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
    public void whenGivenValidInputForNewTag_whenCreatingTag_TagIsCreatedWithRightFields() {
        Tag tag = new Tag(rfidUid, testSongs);
        assertEquals(rfidUid, tag.getRfidUid());

        Set<ConstraintViolation<Tag>> violations = validator.validate(tag);
        assertTrue(violations.isEmpty(), "No validation errors should occur for valid input.");
    }

    @Test
    public void whenGivenNullRfid_forTag_ValidationFails() {
        Tag tag = new Tag(null, testSongs);

        Set<ConstraintViolation<Tag>> violations = validator.validate(tag);
        assertFalse(violations.isEmpty());
        assertEquals("RFID UID cannot be empty", violations.iterator().next().getMessage());
    }

    @Test
    public void whenGivenEmptyRfid_forTag_ValidationFails() {
        Tag tag1 = new Tag("", testSongs);
        Tag tag2 = new Tag(" ", testSongs);

        Set<ConstraintViolation<Tag>> violations = validator.validate(tag1);
        assertFalse(violations.isEmpty());
        assertEquals("RFID UID cannot be empty", violations.iterator().next().getMessage());

        violations = validator.validate(tag2);
        assertFalse(violations.isEmpty());
        assertEquals("RFID UID must be between 7 and 16 characters", violations.iterator().next().getMessage());
        // assertEquals("RFID UID cannot be empty", violations.iterator().next().getMessage());
    }

    @Test
    public void givenInvalidSongList_whenCreatingTag_thenValidationFails() {
        Tag tag = new Tag(rfidUid, null);

        Set<ConstraintViolation<Tag>> violations = validator.validate(tag);
        assertFalse(violations.isEmpty());
        assertEquals("Songs cannot be null", violations.iterator().next().getMessage());
    }
     
}
