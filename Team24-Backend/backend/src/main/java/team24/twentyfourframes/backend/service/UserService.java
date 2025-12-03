package team24.twentyfourframes.backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import team24.twentyfourframes.backend.model.Song;
import team24.twentyfourframes.backend.model.Tag;
import team24.twentyfourframes.backend.model.User;
import team24.twentyfourframes.backend.model.UserRole;
import team24.twentyfourframes.backend.repository.UserRepository;

@Service
public class UserService {

    private final SongService songService;

    @Autowired
    private UserRepository userRepository;

    UserService(SongService songService) {
        this.songService = songService;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public boolean userExists(String username) {
        return userRepository.existsByUsername(username);
    }

    public User userByUsername(String username) {
        if (!userExists(username)) {
            throw new RuntimeException("User with that username not found");
        }
        return userRepository.findByUsername(username);
    }

    public List<Song> getAllSongsByUsername(String username) {
        User user = userByUsername(username);
        if (user.getRole() == UserRole.ADMIN){
            return songService.getAllSongs();
        }
        Tag tag = user.getTag();
        System.out.println("Tag: " + tag);
        List<Song> songs = tag.getSongs();
        return songs;
    }

    public List<User> getAllUsersByName(String user, String name) {
        UserRole requesterRole = userByUsername(user).getRole();
        boolean isNameEmpty = (name == null || name.isEmpty());

        if (requesterRole == UserRole.ADMIN) {
            return isNameEmpty
                ? getAllUsers()
                : userRepository.findByUsernameContainingIgnoreCase(name);
        } else {
            return isNameEmpty
                ? userRepository.findByRole(UserRole.USER)
                : userRepository.findByUsernameContainingIgnoreCaseAndRole(name, UserRole.USER);
        }
    }
}
