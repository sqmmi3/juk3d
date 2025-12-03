package team24.twentyfourframes.backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotBlank(message = "Username cannot be empty")
    private String username;

    @NotBlank(message = "Password cannot be empty")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    private UserRole role;

    @NotNull(message = "Tag cannot be empty")
    @OneToOne
    @JoinColumn(name = "tag_id")
    private Tag tag;

    protected User() {}

    public User(String username, String password, Tag tag) {
        this.username = username;
        this.setPassword(password);
        this.tag = tag;
        this.role = UserRole.USER;
    }

    public User(String username, String password, Tag tag, String role) {
        this.username = username;
        this.setPassword(password);
        this.tag = tag;
        this.setRole(role);
    }

    public User(String username, String password, Tag tag, UserRole role) {
        this.username = username;
        this.setPassword(password);
        this.tag = tag;
        this.role = role;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        if (password == null) {
            throw new RuntimeException("Password cannot be empty");
        }
        boolean containsUpper = false;
        boolean containsDigit = false;
        for (Character c : password.toCharArray()) {
            if (containsDigit && containsUpper) {
                break;
            } else if (!containsDigit && Character.isDigit(c)) {
                containsDigit = true;
            } else if (!containsUpper && Character.isUpperCase(c)) {
                containsUpper = true;
            }
        }
        if (!containsUpper) {
            throw new RuntimeException("Password must contain at least one uppercase character");
        } else if (!containsDigit) {
            throw new RuntimeException("Password must contain at least one number");
        }
        this.password = password;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(String role) {
        if (role.isBlank()) {
            throw new RuntimeException("Role cannot be blank");
        } else if (role.equalsIgnoreCase("USER")) {
            this.role = UserRole.USER;
        } else if (role.equalsIgnoreCase("ADMIN")) {
            this.role = UserRole.ADMIN;
        } else {
            throw new RuntimeException("Unknown role " + role.toUpperCase());
        }
    }

    public void setRole(UserRole role) {
        this.role = role;
    }

    public Tag getTag() {
        return tag;
    }

    public void setTag(Tag tag) {
        this.tag = tag;
    }

}