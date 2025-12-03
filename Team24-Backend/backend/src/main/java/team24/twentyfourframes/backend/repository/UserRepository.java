package team24.twentyfourframes.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import team24.twentyfourframes.backend.model.User;
import team24.twentyfourframes.backend.model.UserRole;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    User findByUsername(String username);

    boolean existsByUsername(String username);

    List<User> findByUsernameContainingIgnoreCase(String username);

    List<User> findByUsernameContainingIgnoreCaseAndRole(String username, UserRole role);

    List<User> findByRole(UserRole user);

}
