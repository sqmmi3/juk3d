package team24.twentyfourframes.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import team24.twentyfourframes.backend.model.Card;

@Repository
public interface CardRepository extends JpaRepository<Card, String> {

    void deleteBySongId(Long songId);
    
}
