package team24.twentyfourframes.backend.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
public class Card {

    @Id
    @Column(name = "id")
    @Size(min=7, max=16, message = "RFID UID must be between 7 and 16 characters") //The iso standard for RFID cards given to us are only 8 characters long, but outside this project and UID of a rfid can be up to 16 characters long
    @NotBlank(message = "RFID UID cannot be empty")
    private String rfidUid; //ISO 14443A standard (NFC Type A)

    @NotNull(message = "Song cannot be null")
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "song_id")
    private Song song;

    protected Card() {}

    public Card(String rfidUid, Song song) {
        this.rfidUid = rfidUid;
        this.song = song;
    }

    public String getRfidUid() {
        return rfidUid;
    }

    public void setRfidUid(String rfidUid) {
        this.rfidUid = rfidUid;
    }

    public Song getSong() {
        return song;
    }

    public void setSong(Song song) {
        this.song = song;
    }
    
}
