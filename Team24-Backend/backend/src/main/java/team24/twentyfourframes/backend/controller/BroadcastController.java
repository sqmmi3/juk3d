package team24.twentyfourframes.backend.controller;

import org.springframework.web.bind.annotation.*;

import team24.twentyfourframes.backend.model.MusicControl;
import team24.twentyfourframes.backend.service.WebSocketService;

@RestController
@RequestMapping("/broadcast")
public class BroadcastController {

    private final WebSocketService pushService;

    public BroadcastController(WebSocketService pushService) {
        this.pushService = pushService;
    }

    @PostMapping
    public void broadcastMessage(@RequestBody MusicControl musicControl) {
        pushService.sendToAll(musicControl);
    }
}
