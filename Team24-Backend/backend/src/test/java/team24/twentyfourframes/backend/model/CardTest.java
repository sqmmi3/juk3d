package team24.twentyfourframes.backend.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

public class CardTest {
    private static ValidatorFactory validatorFactory;
    private static Validator validator;

    private String rfidUid = "A beautiful card";
    private Song song = new Song("Livin' la Vida Loca", "https://example.com/livin-la-vida-loca.mp3",
            "Ricky Martin", java.time.Duration.ofSeconds(200));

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
    public void whenGivenValidInputForCard_whenCreatingCard_CardIsCreatedWithRightFields() {
        Card card = new Card(rfidUid, song);
        assertEquals(rfidUid, card.getRfidUid());
        assertEquals(song, card.getSong());

        Set<ConstraintViolation<Card>> violations = validator.validate(card);
        assertTrue(violations.isEmpty(), "No validation errors should occur for valid input.");
    }

    @Test
    public void whenGivenNullRfid_forCard_ValidationFails() {
        Card card = new Card(null, song);

        Set<ConstraintViolation<Card>> violations = validator.validate(card);
        assertFalse(violations.isEmpty());
        assertEquals("RFID UID cannot be empty", violations.iterator().next().getMessage());
    }

    @Test
    public void whenGivenWrongFormatForRfid_forCard_ValidationFails() {
        Card card = new Card("012345", song);

        Set<ConstraintViolation<Card>> violations = validator.validate(card);
        assertFalse(violations.isEmpty());
        assertEquals("RFID UID must be between 7 and 16 characters", violations.iterator().next().getMessage());
    }
    
}
