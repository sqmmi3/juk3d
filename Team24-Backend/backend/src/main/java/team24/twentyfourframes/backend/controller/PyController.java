package team24.twentyfourframes.backend.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class PyController {
    @MessageMapping("/chat") // from client to server
    @SendTo("/pySubscription") // broadcast destination
    public String sendMessage() {
        return "wooooow";
    }
}
