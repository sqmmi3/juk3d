package team24.twentyfourframes.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import team24.twentyfourframes.backend.model.Song;

@Repository
public interface SongRepository extends JpaRepository<Song, Long> {

    boolean existsByUrl(String url);
}
