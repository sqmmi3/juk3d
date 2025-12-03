package team24.twentyfourframes.backend.model;

public class MusicControl {
    private String url;
    private String title;
    private String artist;
    private String action;
    

    public MusicControl() {
    }

    public MusicControl(String url, String title,String artist) {
        this.url = url;
        this.title = title;
        this.artist = artist;
    }

    public MusicControl(String action) {
        this.action = action;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }
    
}
