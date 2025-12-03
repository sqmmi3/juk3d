package team24.twentyfourframes.backend.model;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class UserTest {

    private static ValidatorFactory validatorFactory;
    private static Validator validator;

    private Tag tag = new Tag("1234567");
    private String username = "admin1";
    private String password = "Admin123";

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
    public void givenValidUsernameAndPassword_whenCreatingUser_thenUserIsCreatedWithThoseValues() {
        User user = new User(username, password, tag);
        assertEquals(username, user.getUsername());
        assertEquals(password, user.getPassword());
        assertEquals(tag, user.getTag());

        Set<ConstraintViolation<User>> violations = validator.validate(user);
        assertTrue(violations.isEmpty());
    }

    @Test
    public void givenInvalidUsername_whenCreatingUser_thenExceptionIsThrown() {
        User user1 = new User(null, password, tag);
        User user2 = new User("", password, tag);
        User user3 = new User("   ", password, tag);

        Set<ConstraintViolation<User>> violations1 = validator.validate(user1);
        Set<ConstraintViolation<User>> violations2 = validator.validate(user2);
        Set<ConstraintViolation<User>> violations3 = validator.validate(user3);

        assertFalse(violations1.isEmpty());
        assertEquals("Username cannot be empty", violations1.iterator().next().getMessage());
        assertFalse(violations2.isEmpty());
        assertEquals("Username cannot be empty", violations2.iterator().next().getMessage());
        assertFalse(violations3.isEmpty());
        assertEquals("Username cannot be empty", violations3.iterator().next().getMessage());
    }

    @Test
    public void givenInvalidPassword_whenCreatingUser_thenExceptionIsThrown() {
        Exception exc1 = assertThrows(RuntimeException.class,
                () -> new User(username, null, tag));
        assertEquals("Password cannot be empty", exc1.getMessage());

        Exception exc2 = assertThrows(RuntimeException.class,
                () -> new User(username, "admin123", tag));
        assertEquals("Password must contain at least one uppercase character", exc2.getMessage());

        Exception exc3 = assertThrows(RuntimeException.class,
                () -> new User(username, "AdminOne", tag));
        assertEquals("Password must contain at least one number", exc3.getMessage());

        User user = new User(username, "Pass1", tag);
        Set<ConstraintViolation<User>> violations = validator.validate(user);
        assertFalse(violations.isEmpty());
        assertEquals("Password must be at least 6 characters", violations.iterator().next().getMessage());
    }

    @Test
    public void givenInvalidTag_whenCreatingUser_thenExceptionIsThrown() {
        User user = new User(username, password, null);
        Set<ConstraintViolation<User>> violations = validator.validate(user);
        assertFalse(violations.isEmpty());
        assertEquals("Tag cannot be empty", violations.iterator().next().getMessage());
    }

    @Test
    public void givenInvalidRole_whenCreatingUser_thenExceptionIsThrown() {
        Exception exc1 = assertThrows(RuntimeException.class,
                () -> new User(username, password, tag, ""));
        assertEquals("Role cannot be blank", exc1.getMessage());

        Exception exc2 = assertThrows(RuntimeException.class,
                () -> new User(username, password, tag, " "));
        assertEquals("Role cannot be blank", exc2.getMessage());
    }
}
