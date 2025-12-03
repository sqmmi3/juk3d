package team24.twentyfourframes.backend.service;

import org.springframework.stereotype.Service;
import team24.twentyfourframes.backend.model.User;
import team24.twentyfourframes.backend.repository.UserRepository;

@Service
public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User login(String username, String password) throws Exception {
    User user = userRepository.findByUsername(username);
    if (user == null) {
        throw new Exception("User not found");
    }

    if (!user.getPassword().equals(password)) {
        throw new Exception("Invalid password");
    }

    return user;
}

}
