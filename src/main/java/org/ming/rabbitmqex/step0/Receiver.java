package org.ming.rabbitmqex.step0;

import org.springframework.stereotype.Component;

@Component
public class Receiver
{
    public void receiveMessage(String msg) {
        System.out.println("[#] Received: " + msg);
    }
}
