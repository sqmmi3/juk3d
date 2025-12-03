package team24.twentyfourframes.backend.service;

import java.time.Duration;
import java.util.Optional;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Service;

import team24.twentyfourframes.backend.model.MusicControl;
import team24.twentyfourframes.backend.model.Song;
import team24.twentyfourframes.backend.model.Tag;
import team24.twentyfourframes.backend.repository.TagRepository;

@Service
public class TagService {
    
    private WebSocketService webSocketService;

    private TagRepository tagRepository;
    private ScheduledExecutorService scheduler;
    private volatile boolean isPlaying = false;

    public TagService(TagRepository tagRepository, WebSocketService webSocketService) {
        this.tagRepository = tagRepository;
        this.webSocketService = webSocketService;
    }

    public Optional<Tag> getTagByRfidUid(String RfidUid) {
        return tagRepository.findById(RfidUid); 
    }

    public void stopScheduler() {
        isPlaying = false;
        if (scheduler != null && !scheduler.isShutdown()) {
            scheduler.shutdownNow();
    }
}

    public void playTagByRfidUid(String rfidUid) {
        Tag tag = tagRepository.findById(rfidUid).orElseThrow(
            () -> new RuntimeException("Tag with RFID UID: " + rfidUid + " not found."));
        if (tag.getSongs().isEmpty()) return;

    // Stop any previous scheduler
        stopScheduler();

    scheduler = Executors.newSingleThreadScheduledExecutor();
    AtomicInteger index = new AtomicInteger(0);
    isPlaying = true;

    Runnable playNext = new Runnable() {
        @Override
        public void run() {
            if (!isPlaying) {
                scheduler.shutdown();
                return;
            }

            if (index.get() < tag.getSongs().size()) {
                Song song = tag.getSongs().get(index.getAndIncrement());
                String url = song.getUrl();
                String title = song.getTitle(); 
                String artist = song.getArtist();
                Duration duration = song.getDuration();
                MusicControl command = new MusicControl(url, title, artist);
                webSocketService.sendToAll(command);
                System.out.println("Playing song: " + title + " by " + artist);

                scheduler.schedule(this, duration.getSeconds() + 2, TimeUnit.SECONDS);
            } else {
                scheduler.shutdown();
            }
        }
    };

    scheduler.schedule(playNext, 0, TimeUnit.SECONDS);
}
}
