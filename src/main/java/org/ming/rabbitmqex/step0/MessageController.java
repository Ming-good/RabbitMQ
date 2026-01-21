package org.ming.rabbitmqex.step0;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/message")
@RestController
@RequiredArgsConstructor
public class MessageController {

    private final Sender sender;

    @PostMapping("/send")
    public String sendMessage(@RequestBody String msg) {
        sender.send(msg);
        return "[#] Message sent successfully! " + msg;
    }
}
