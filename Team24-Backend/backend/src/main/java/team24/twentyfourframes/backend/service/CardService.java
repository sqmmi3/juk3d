package team24.twentyfourframes.backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import team24.twentyfourframes.backend.model.Card;
import team24.twentyfourframes.backend.model.MusicControl;
import team24.twentyfourframes.backend.repository.CardRepository;

@Service
public class CardService {

    private CardRepository cardRepository;

    private WebSocketService webSocketService;

    public CardService(CardRepository cardRepository, WebSocketService webSocketService) {
        this.cardRepository = cardRepository;
        this.webSocketService = webSocketService;
    }

    public List<Card> getAllCards() {
        return cardRepository.findAll();
    }

    public Optional<Card> getCardByRfidUid(String RfidUid) {
        return cardRepository.findById(RfidUid);
    }

    public Card playCardByRfidUid(String rfidUid) {
        Card card = cardRepository.findById(rfidUid).orElseThrow(
                () -> new RuntimeException("Card with RFID UID: " + rfidUid + " not found."));
        String url = card.getSong().getUrl();
        String title = card.getSong().getTitle();
        String artist = card.getSong().getArtist();
        MusicControl command = new MusicControl(url, title,artist);
        webSocketService.sendToAll(command);
        System.out.println("Playing song: " + title + " by " + artist);
        return card;
    }
}
