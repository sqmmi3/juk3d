package team24.twentyfourframes.backend.service;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import team24.twentyfourframes.backend.model.MusicControl;

@Service
public class WebSocketService {

    private final SimpMessagingTemplate messagingTemplate;

    public WebSocketService(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    public void sendToAll(MusicControl musicControl) {
        System.out.println(musicControl);
        messagingTemplate.convertAndSend("/pySubscription", musicControl);
    }
}