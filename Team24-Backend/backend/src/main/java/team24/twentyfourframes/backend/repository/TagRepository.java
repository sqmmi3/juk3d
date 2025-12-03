package team24.twentyfourframes.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import team24.twentyfourframes.backend.model.Tag;

@Repository
public interface TagRepository extends JpaRepository<Tag, String> {
    
}
