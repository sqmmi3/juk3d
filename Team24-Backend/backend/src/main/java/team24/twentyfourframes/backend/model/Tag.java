package team24.twentyfourframes.backend.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity 
public class Tag {

    @Id
    @Column(name = "id")
    @NotBlank(message = "RFID UID cannot be empty")
    @Size(min=7, max=16, message = "RFID UID must be between 7 and 16 characters") 
    private String rfidUid;

    @NotNull(message = "Songs cannot be null")
    @ManyToMany
    @JoinTable(
        name = "playlist_song",
        joinColumns = @JoinColumn(name = "playlist_id"),
        inverseJoinColumns = @JoinColumn(name = "song_id")
        )
    @JsonManagedReference
    private List<Song> songs = new ArrayList<>();

    protected Tag() {}

    public Tag(String rfidUid, List<Song> songs) {
        this.rfidUid = rfidUid;
        this.songs = songs;
    }

    public Tag(String rfidUid) {
        this.rfidUid = rfidUid;
        this.songs = new ArrayList<>();
    }

    public String getRfidUid() {
        return rfidUid;
    }

    public void setRfidUid(String rfidUid) {
        this.rfidUid = rfidUid;
    }
    
    public List<Song> getSongs() {
        return songs;
    }

    public void setSongs(List<Song> songs) {
        this.songs = songs;
    }
    
}
