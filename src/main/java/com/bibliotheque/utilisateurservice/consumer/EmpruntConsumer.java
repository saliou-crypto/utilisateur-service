package com.bibliotheque.utilisateurservice.consumer;

import com.bibliotheque.utilisateurservice.config.RabbitMQConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class EmpruntConsumer {

    @RabbitListener(queues = RabbitMQConfig.QUEUE_NAME)
    public void consommerEmpruntCree(String message) {
        log.info("========================================");
        log.info("Notification reçue : {}", message);
        log.info("========================================");
    }
}