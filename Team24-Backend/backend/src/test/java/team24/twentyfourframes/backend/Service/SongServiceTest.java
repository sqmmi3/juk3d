package team24.twentyfourframes.backend.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataAccessResourceFailureException;

import team24.twentyfourframes.backend.model.Card;
import team24.twentyfourframes.backend.model.Song;
import team24.twentyfourframes.backend.repository.CardRepository;
import team24.twentyfourframes.backend.repository.SongRepository;

@ExtendWith(MockitoExtension.class)
public class SongServiceTest {
    
    @Mock
    private SongRepository songRepository;
    
    @Mock 
    private CardRepository cardRepository;

    @Mock
    private UserService userService;  

    @InjectMocks
    private SongService songService;

    @Test
    void testGetSongUrlByRFID() {
        String rfid = "123ABC";
        String expectedUrl = "http://song.url";
        Song song = new Song("Title", expectedUrl,"Artist", Duration.ofSeconds(200));
        Card card = new Card(rfid, song);

        when(cardRepository.findById(rfid)).thenReturn(Optional.of(card));
        String result = songService.getUrlByRFID(rfid);
        assertNotNull(result);
        assertEquals(expectedUrl, result);
        verify(cardRepository, times(1)).findById(rfid);
    }


    @Test
    void testAddSong() {
        Song newSong = new Song("New Song", "https://example.com/new","Artist", Duration.ofSeconds(123));

        when(songRepository.save(newSong)).thenReturn(newSong);
        when(songRepository.findAll()).thenReturn(Arrays.asList(newSong));

        Song addedSong = songService.addSong(newSong);
        verify(songRepository, times(1)).save(newSong);
        assertEquals(newSong, addedSong);
        List<Song> songs = songService.getAllSongs(); 
        assertTrue(songs.contains(newSong));
    }

    @Test
    void deleteSong_HappyCase_ReturnsSuccessMessage() {
        Long songId = 1L;
        doNothing().when(cardRepository).deleteBySongId(songId);
        doNothing().when(songRepository).deleteById(songId);
        String result = songService.deleteSong(songId);
        verify(cardRepository).deleteBySongId(songId);
        verify(songRepository).deleteById(songId);
        assertEquals("song was deleted successfully", result);
    }

    @Test
    void deleteSong_UnhappyCase_ThrowsRuntimeException() {
        Long songId = 999L;
        doThrow(new RuntimeException()).when(songRepository).deleteById(songId);
        assertThrows(RuntimeException.class, () -> songService.deleteSong(songId));
        verify(songRepository).deleteById(songId);
    }


    @Test
    void deleteSong_DatabaseConnectionFailure_ThrowsRuntimeException() {
        Long songId = 1L;
        DataAccessResourceFailureException connectionException = 
            new DataAccessResourceFailureException("Could not connect to database server");
        doThrow(connectionException)
            .when(cardRepository).deleteBySongId(songId);
        Exception exception = assertThrows(RuntimeException.class, () -> {
            songService.deleteSong(songId);
        });    
        assertTrue(exception.getMessage().contains("Could not connect to database server"), 
                "Exception should contain the original error message");
        verify(cardRepository).deleteBySongId(songId);
        verify(songRepository, never()).deleteById(anyLong());
    }

}
