package team24.twentyfourframes.backend.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import java.time.Duration;
import java.util.List;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import team24.twentyfourframes.backend.model.Tag;
import team24.twentyfourframes.backend.model.Song;
import team24.twentyfourframes.backend.repository.TagRepository;

@ExtendWith(MockitoExtension.class)
public class TagServiceTest {
    
    @Mock
    private TagRepository tagRepository;

    @InjectMocks
    private TagService tagService;

    private Tag tag1;
    // private Tag tag2;
    // private Tag tag3;

    @BeforeEach
    void setUp() {
        List<Song> songs = List.of(
            new Song("Bohemian Rhapsody", "https://example.com/queen", "Queen",Duration.ofSeconds(354)),
            new Song("Imagine", "https://example.com/lennon", "John Lennon", Duration.ofSeconds(183)),
            new Song("Billie Jean", "https://example.com/jackson","Michael Jackson", Duration.ofSeconds(294))
        );

        tag1 = new Tag("dgfdg453", List.of(songs.get(0),songs.get(1)));
        // tag2 = new Tag("dgh542d1", List.of());
        // tag3 = new Tag("dfg45dh4", List.of(songs.get(1),songs.get(2)));
    }

    @Test
    public void testGetTagByRfidUid() {
        when(tagRepository.findById("dgfdg453")).thenReturn(Optional.of(tag1));

        Optional<Tag> result = tagService.getTagByRfidUid("dgfdg453");
        assertTrue(result.isPresent());
        assertEquals(tag1, result.get());
    }

}
