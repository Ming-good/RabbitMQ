package org.ming.rabbitmqex.step0;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

/*
*  실질적으로 생산자임.
* */
@Component
@RequiredArgsConstructor
public class Sender {
    private final RabbitTemplate rabbitTemplate;

    public void send(String msg) {
        rabbitTemplate.convertAndSend(RabbitMQConfig.QUEUE_NAME, msg);
        System.out.println("[#] Sent: " + msg);
    }
}
