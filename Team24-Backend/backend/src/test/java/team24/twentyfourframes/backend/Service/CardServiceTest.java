package team24.twentyfourframes.backend.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import team24.twentyfourframes.backend.model.Card;
import team24.twentyfourframes.backend.model.Song;
import team24.twentyfourframes.backend.repository.CardRepository;

@ExtendWith(MockitoExtension.class)
public class CardServiceTest {
    
    @Mock
    private CardRepository cardRepository;

    @InjectMocks
    private CardService cardService;

    private Card card1;
    private Card card2;
    private Card card3;

    @BeforeEach
    void setUp() {
        List<Song> songs = List.of(
            new Song("Bohemian Rhapsody", "https://example.com/queen", "Queen",Duration.ofSeconds(354)),
            new Song("Imagine", "https://example.com/lennon", "John Lennon", Duration.ofSeconds(183)),
            new Song("Billie Jean", "https://example.com/jackson","Michael Jackson", Duration.ofSeconds(294))
        );

        card1 = new Card("37 197 102 92", songs.get(0));
        card2 = new Card("37 197 102 93", songs.get(1));
        card3 = new Card("37 197 102 94", songs.get(2));
    }

    @Test
    void testGetAllCards() {
        List<Card> cards = Arrays.asList(card1, card2, card3);
        when(cardRepository.findAll()).thenReturn(cards);

        List<Card> result = cardService.getAllCards();

        assertNotNull(result);
        assertEquals(3, result.size());
        verify(cardRepository, times(1)).findAll();
    }
}
