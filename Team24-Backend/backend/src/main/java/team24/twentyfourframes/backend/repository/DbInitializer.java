package team24.twentyfourframes.backend.repository;

import java.time.Duration;
import java.util.List;

import team24.twentyfourframes.backend.model.User;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import team24.twentyfourframes.backend.model.Card;
import team24.twentyfourframes.backend.model.Song;
import team24.twentyfourframes.backend.model.Tag;

@Component
public class DbInitializer {

    private SongRepository songRepository;
    private CardRepository cardRepository;
    private UserRepository userRepository;
    private TagRepository tagRepository;    
    public DbInitializer(SongRepository songRepository, CardRepository cardRepository, UserRepository userRepository, TagRepository tagRepository) {
        this.songRepository = songRepository;
        this.cardRepository = cardRepository;
        this.userRepository = userRepository;
        this.tagRepository = tagRepository;
    }    
    public void clearAll() {
            songRepository.deleteAll();
    }    
    @PostConstruct
    public void init() {
        clearAll();    
        // Bohemian Rhapsody, Queen, 1975-10-31, Rock, https://example.com/queen
        // Imagine, John Lennon, 1971-10-11, Pop, https://example.com/lennon
        // Billie Jean, Michael Jackson, 1983-01-02, Pop, https://example.com/jackson
        // Smells Like Teen Spirit, Nirvana, 1991-09-10, Grunge,
        // https://example.com/nirvana
        // Hey Jude, The Beatles, 1968-08-26, Rock, https://example.com/beatles
        // Rolling in the Deep, Adele, 2010-11-29, Soul, https://example.com/adele
        // Shake It Off, Taylor Swift, 2014-08-18, Pop, https://example.com/taylor
        // Lose Yourself, Eminem, 2002-10-28, Hip-Hop, https://example.com/eminem
        // Uptown Funk, Mark Ronson ft. Bruno Mars, 2014-11-10, Funk,
        // https://example.com/funk
        // Blinding Lights, The Weeknd, 2019-11-29, Synthpop, https://example.com/weeknd    
        List<Song> songs = List.of(
            new Song("Bohemian Rhapsody",
                "https://team24-pythonserver-itip-project24.apps.okd.ucll.cloud/uploads/1-11%20Bohemian%20Rhapsody%201.mp3","Queen",Duration.ofSeconds(354)),
            new Song("Imagine",
                "https://team24-pythonserver-itip-project24.apps.okd.ucll.cloud/uploads/01%20Imagine%201.mp3","John Lennon",Duration.ofSeconds(183)),
            new Song("Billie Jean",
                "https://team24-pythonserver-itip-project24.apps.okd.ucll.cloud/uploads/06%20Billie%20Jean%201.mp3","Michael Jackson",Duration.ofSeconds(294)),
            new Song("Rolling in the Deep",
                "https://team24-pythonserver-itip-project24.apps.okd.ucll.cloud/uploads/01%20Rolling%20In%20the%20Deep.mp3","Adele",Duration.ofSeconds(228)),
            new Song("Shake It Off",
                "https://team24-pythonserver-itip-project24.apps.okd.ucll.cloud/uploads/before_i_go_to_bed.mp3","Taylor Swift",Duration.ofSeconds(219)),
            new Song("Lose Yourself",
                "https://team24-pythonserver-itip-project24.apps.okd.ucll.cloud/uploads/01%20Lose%20Yourself%201.mp3","EMINEM",Duration.ofSeconds(326)),
            new Song("Aria Math",
                "https://team24-pythonserver-itip-project24.apps.okd.ucll.cloud/uploads/aria%20math.mp3","Minecraft C418",Duration.ofSeconds(310)),
            new Song("Blinding Lights",
                "https://team24-pythonserver-itip-project24.apps.okd.ucll.cloud/uploads/01%20Blinding%20Lights%201-1.mp3","The Weeknd",Duration.ofSeconds(200)));
        List<Card> cards = List.of(
            new Card("94b6975b", songs.get(0)),
            new Card("6b8126e3", songs.get(1)),
            new Card("9b9121e3", songs.get(2)),
            new Card("6bb03de3", songs.get(3)),
            new Card("bbd22be3", songs.get(4)),
            new Card("4b28de3", songs.get(5)),
            new Card("cbf25e3", songs.get(6)));
        List<Tag> tags = List.of(
            new Tag("695aee2", List.of(songs.get(0), songs.get(1))),
            new Tag("9c9c4849", List.of(songs.get(4), songs.get(5))),
            new Tag("12345678", List.of(songs.get(2), songs.get(3)))
        );
        List<User> users = List.of(
            new User("admin", "Admin1", tags.get(0), "ADMIN"),
            new User("user", "Userino20", tags.get(1)),
            new User("maxime", "Femboy_Lover420", tags.get(2)));    
        songRepository.saveAll(songs);
        cardRepository.saveAll(cards);
        tagRepository.saveAll(tags);
        userRepository.saveAll(users);
    }
}
